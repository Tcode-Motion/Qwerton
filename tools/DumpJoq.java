package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import java.io.File;

public class DumpJoq {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        try (java.util.zip.ZipFile zf = new java.util.zip.ZipFile(apkFile)) {
            for (int i = 1; i <= 10; i++) {
                String entryName = i == 1 ? "classes.dex" : "classes" + i + ".dex";
                if (zf.getEntry(entryName) == null) continue;
                var smaliDex = DexFileFactory.loadDexEntry(apkFile, entryName, true, Opcodes.getDefault());
                for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
                    if (cd.getType().equals("Laaiy;")) {
                        System.out.println("Found Laaiy; in " + entryName + " super=" + cd.getSuperclass());
                        for (var f : cd.getFields()) {
                            System.out.println("  Field: " + f.getName() + " : " + f.getType());
                        }
                        for (var m : cd.getMethods()) {
                            System.out.println("  Method: " + m.getName() + " -> " + m.getReturnType());
                            var impl = m.getImplementation();
                            if (impl != null) {
                                for (var inst : impl.getInstructions()) {
                                    if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) {
                                        System.out.println("      " + inst.getOpcode().name + " " + ((com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) inst).getReference());
                                    } else {
                                        System.out.println("      " + inst.getOpcode().name);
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
