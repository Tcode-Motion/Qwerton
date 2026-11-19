package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import java.io.File;

public class DumpJoj {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes2.dex", true, Opcodes.getDefault());
        for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
            for (Method m : cd.getMethods()) {
                MethodImplementation impl = m.getImplementation();
                if (impl != null) {
                    boolean writesP = false;
                    for (Instruction inst : impl.getInstructions()) {
                        if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) {
                            var ref = ((com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) inst).getReference();
                            if (ref instanceof com.android.tools.smali.dexlib2.iface.reference.FieldReference) {
                                var fr = (com.android.tools.smali.dexlib2.iface.reference.FieldReference) ref;
                                if (fr.getDefiningClass().equals("Ljoj;") && fr.getName().equals("p") && inst.getOpcode().name.startsWith("iput")) {
                                    writesP = true;
                                    break;
                                }
                            }
                        }
                    }
                    if (writesP) {
                        System.out.println("Method " + cd.getType() + "->" + m.getName() + " writes Ljoj;->p:");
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
