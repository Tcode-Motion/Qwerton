package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcode;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.immutable.ImmutableClassDef;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethod;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethodImplementation;
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction11x;
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction21c;
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction35c;
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableMethodReference;
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableTypeReference;
import com.android.tools.smali.dexlib2.writer.io.FileDataStore;
import com.android.tools.smali.dexlib2.writer.pool.DexPool;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PatchClasses4 {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/output/Qwerton.apk");
        File outFile = new File("02-MY-KEYBOARD/scratch/classes4_patched.dex");

        Opcodes opcodes = Opcodes.getDefault();
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes4.dex", true, opcodes);

        DexPool pool = new DexPool(opcodes);
        boolean patched = false;

        for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
            if (cd.getType().equals("Laait;")) {
                List<Method> newMethods = new ArrayList<>();
                for (Method m : cd.getMethods()) {
                    if (m.getName().equals("b") && m.getReturnType().equals("Lmek;")) {
                        System.out.println("Patching Laait.b in classes4.dex...");

                        var methodRef = new ImmutableMethodReference(
                                "Lcom/akshaykadam/pixelboard/extension/ocr/UniversalTextRecognizer;",
                                "process",
                                Arrays.asList("Ljava/lang/Object;", "Ljava/lang/Object;"),
                                "Ljava/lang/Object;"
                        );

                        List<Instruction> instructions = new ArrayList<>();
                        // 1. invoke-static {v0, v1}, UniversalTextRecognizer.process
                        instructions.add(new ImmutableInstruction35c(
                                Opcode.INVOKE_STATIC,
                                2, // 2 registers
                                0, 1, 0, 0, 0,
                                methodRef
                        ));
                        // 2. move-result-object v0
                        instructions.add(new ImmutableInstruction11x(
                                Opcode.MOVE_RESULT_OBJECT,
                                0
                        ));
                        // 3. check-cast v0, Lmek;
                        instructions.add(new ImmutableInstruction21c(
                                Opcode.CHECK_CAST,
                                0,
                                new ImmutableTypeReference("Lmek;")
                        ));
                        // 4. return-object v0
                        instructions.add(new ImmutableInstruction11x(
                                Opcode.RETURN_OBJECT,
                                0
                        ));

                        MethodImplementation newImpl = new ImmutableMethodImplementation(
                                2, // register count
                                instructions,
                                null, // try blocks
                                null  // debug items
                        );

                        newMethods.add(new ImmutableMethod(
                                m.getDefiningClass(),
                                m.getName(),
                                m.getParameters(),
                                m.getReturnType(),
                                m.getAccessFlags(),
                                m.getAnnotations(),
                                m.getHiddenApiRestrictions(),
                                newImpl
                        ));
                        patched = true;
                    } else {
                        newMethods.add(m);
                    }
                }

                ClassDef newCd = new ImmutableClassDef(
                        cd.getType(),
                        cd.getAccessFlags(),
                        cd.getSuperclass(),
                        cd.getInterfaces(),
                        cd.getSourceFile(),
                        cd.getAnnotations(),
                        cd.getFields(),
                        newMethods
                );
                pool.internClass(newCd);
            } else {
                pool.internClass(cd);
            }
        }

        if (!patched) {
            throw new IllegalStateException("Failed to find and patch Laait.b in classes4.dex");
        }

        pool.writeTo(new FileDataStore(outFile));
        System.out.println("Successfully wrote patched classes4.dex: " + outFile.getAbsolutePath() + " (" + outFile.length() + " bytes)");
    }
}
