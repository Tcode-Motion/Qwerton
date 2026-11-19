package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction;
import com.android.tools.smali.dexlib2.iface.reference.MethodReference;
import java.io.File;
import java.util.zip.ZipFile;
import java.util.zip.ZipEntry;

public class FindOcrUsage {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        try (ZipFile zf = new ZipFile(apkFile)) {
            for (int i = 1; i <= 10; i++) {
                String entryName = i == 1 ? "classes.dex" : "classes" + i + ".dex";
                ZipEntry entry = zf.getEntry(entryName);
                if (entry == null) continue;
                var smaliDex = DexFileFactory.loadDexEntry(apkFile, entryName, true, Opcodes.getDefault());
                for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
                    for (Method m : cd.getMethods()) {
                        MethodImplementation impl = m.getImplementation();
                        if (impl != null) {
                            for (Instruction inst : impl.getInstructions()) {
                                if (inst instanceof ReferenceInstruction) {
                                    var ref = ((ReferenceInstruction) inst).getReference();
                                    if (ref instanceof MethodReference) {
                                        MethodReference mr = (MethodReference) ref;
                                        if (mr.getDefiningClass().contains("TextRecogni") || mr.getName().contains("getClient")) {
                                            System.out.println("Call: " + mr.getDefiningClass() + "->" + mr.getName() + " in " + cd.getType() + "->" + m.getName() + " (" + entryName + ")");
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
}
