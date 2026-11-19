package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import java.io.File;

public class DumpBitmapSource {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes2.dex", true, Opcodes.getDefault());
        for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
            if (cd.getType().equals("Ljod;")) {
                for (Method m : cd.getMethods()) {
                    if (m.getName().equals("onClick")) {
                        MethodImplementation impl = m.getImplementation();
                        boolean foundBmp = false;
                        int count = 0;
                        for (Instruction inst : impl.getInstructions()) {
                            String s = inst.toString();
                            if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) {
                                s += " " + ((com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction) inst).getReference();
                            }
                            if (s.contains("Bitmap") || s.contains("processBitmap")) {
                                foundBmp = true;
                            }
                            if (foundBmp && count++ < 50) {
                                System.out.println("   " + inst.getOpcode().name + " " + s);
                            }
                        }
                    }
                }
            }
        }
    }
}
