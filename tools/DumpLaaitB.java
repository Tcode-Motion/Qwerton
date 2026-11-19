package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import java.io.File;

public class DumpLaaitB {
    public static void main(String[] args) throws Exception {
        File dexFile = new File("02-MY-KEYBOARD/scratch/classes4_patched.dex");
        var smaliDex = DexFileFactory.loadDexFile(dexFile, Opcodes.getDefault());
        for (ClassDef cd : smaliDex.getClasses()) {
            if (cd.getType().equals("Laait;")) {
                System.out.println("Found Laait in patched dex");
                for (Method m : cd.getMethods()) {
                    if (m.getName().equals("b")) {
                        System.out.println("Method " + m.getName() + " params=" + m.getParameters() + " ret=" + m.getReturnType());
                        MethodImplementation impl = m.getImplementation();
                        System.out.println("Registers: " + impl.getRegisterCount());
                        for (Instruction inst : impl.getInstructions()) {
                            System.out.println("  " + inst.getOpcode().name + " " + inst.getClass().getSimpleName());
                            if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction) {
                                var fri = (com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction) inst;
                                System.out.println("    count=" + fri.getRegisterCount() + " regs: " + fri.getRegisterC() + ", " + fri.getRegisterD());
                            }
                            if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction) {
                                var ori = (com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction) inst;
                                System.out.println("    reg=" + ori.getRegisterA());
                            }
                            if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) {
                                System.out.println("    ref=" + ((com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) inst).getReference());
                            }
                        }
                    }
                }
            }
        }
    }
}
