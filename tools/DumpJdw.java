package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import java.io.File;

public class DumpJdw {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes.dex", true, Opcodes.getDefault());
        for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
            if (cd.getType().equals("Ljdw;")) {
                for (Method m : cd.getMethods()) {
                    System.out.println("Method " + m.getName() + " -> " + m.getReturnType());
                    MethodImplementation impl = m.getImplementation();
                    if (impl != null) {
                        for (Instruction inst : impl.getInstructions()) {
                            if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) {
                                System.out.println("   " + inst.getOpcode().name + " " + ((com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) inst).getReference());
                            } else {
                                System.out.println("   " + inst.getOpcode().name);
                            }
                        }
                    }
                }
            }
        }
    }
}
