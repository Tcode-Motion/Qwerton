package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.Field;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import java.io.File;

public class DumpClass {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        String target = args.length > 0 ? args[0] : "Ljon;";
        if (!target.startsWith("L")) target = "L" + target;
        if (!target.endsWith(";")) target = target + ";";
        for (int i = 1; i <= 5; i++) {
            String dexName = i == 1 ? "classes.dex" : ("classes" + i + ".dex");
            try {
                dumpClass(apkFile, dexName, target);
            } catch (Exception ignored) {}
        }
    }

    static void dumpClass(File apkFile, String entryName, String targetType) throws Exception {
        System.out.println("=== DUMP " + targetType + " in " + entryName + " ===");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, entryName, true, Opcodes.getDefault());
        for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
            if (cd.getType().equals(targetType)) {
                System.out.println("Superclass: " + cd.getSuperclass());
                for (String iface : cd.getInterfaces()) {
                    System.out.println("Interface: " + iface);
                }
                for (Field f : cd.getFields()) {
                    System.out.println("Field: " + f.getName() + " : " + f.getType() + " initial=" + f.getInitialValue());
                }
                for (Method m : cd.getMethods()) {
                    System.out.println("Method: " + m.getName() + m.getParameters() + " -> " + m.getReturnType());
                    MethodImplementation impl = m.getImplementation();
                    if (impl != null) {
                        for (Instruction inst : impl.getInstructions()) {
                            if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) {
                                var ref = ((com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) inst).getReference();
                                System.out.println("    " + inst.getOpcode().name + " ref: " + ref);
                            } else {
                                System.out.println("    " + inst.getOpcode().name);
                            }
                        }
                    }
                }
            }
        }
    }
}
