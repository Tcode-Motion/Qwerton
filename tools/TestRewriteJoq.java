package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction;
import com.android.tools.smali.dexlib2.iface.reference.MethodReference;
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction35c;
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableMethodReference;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestRewriteJoq {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes.dex", true, Opcodes.getDefault());
        for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
            if (cd.getType().equals("Ljoq;")) {
                for (Method m : cd.getMethods()) {
                    if (m.getName().equals("a")) {
                        MethodImplementation impl = m.getImplementation();
                        for (Instruction inst : impl.getInstructions()) {
                            if (inst instanceof ReferenceInstruction) {
                                var ref = ((ReferenceInstruction) inst).getReference();
                                if (ref instanceof MethodReference) {
                                    MethodReference mr = (MethodReference) ref;
                                    if (mr.getDefiningClass().equals("Lj$/util/Optional;") && mr.getName().equals("of")) {
                                        System.out.println("Found match to rewrite: " + inst);
                                        var fiveReg = (com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction) inst;
                                        var newRef = new ImmutableMethodReference(
                                            "Lcom/akshaykadam/pixelboard/extension/ocr/UniversalTextRecognizer;",
                                            "wrap",
                                            Arrays.asList("Ljava/lang/Object;"),
                                            "Ljava/lang/Object;"
                                        );
                                        var newInst = new ImmutableInstruction35c(
                                            inst.getOpcode(),
                                            1, // register count
                                            fiveReg.getRegisterC(),
                                            0, 0, 0, 0,
                                            newRef
                                        );
                                        System.out.println("Rewritten instruction: " + newInst.getOpcode().name + " " + newInst.getReference());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
