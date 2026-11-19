package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import java.io.File;

public class DumpJoqMethodA {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes.dex", true, Opcodes.getDefault());
        for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
            if (cd.getType().equals("Ljoq;")) {
                for (Method m : cd.getMethods()) {
                    if (m.getName().equals("a")) {
                        MethodImplementation impl = m.getImplementation();
                        System.out.println("Registers: " + impl.getRegisterCount());
                        for (Instruction inst : impl.getInstructions()) {
                            String refStr = "";
                            if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) {
                                refStr = " " + ((com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) inst).getReference();
                            }
                            String regStr = "";
                            if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction) {
                                regStr = " v" + ((com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction) inst).getRegisterA();
                            } else if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction) {
                                regStr = " v" + ((com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction) inst).getRegisterA() + ", v" + ((com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction) inst).getRegisterB();
                            } else if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction) {
                                var fri = (com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction) inst;
                                regStr = " {" + fri.getRegisterC() + ", " + fri.getRegisterD() + ", " + fri.getRegisterE() + ", " + fri.getRegisterF() + ", " + fri.getRegisterG() + "}";
                            }
                            System.out.println("   " + inst.getOpcode().name + regStr + refStr);
                        }
                    }
                }
            }
        }
    }
}
