package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.DexFile;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction;

import java.io.File;

public class DumpBuildRootScreen {
    public static void main(String[] args) throws Exception {
        File dexFile = new File("02-MY-KEYBOARD/scratch/classes_patched.dex");
        DexFile dex = DexFileFactory.loadDexFile(dexFile, Opcodes.getDefault());

        for (ClassDef cd : dex.getClasses()) {
            if (cd.getType().equals("Lcom/akshaykadam/pixelboard/extension/settings/GboardPatchesSettingsActivity;")) {
                for (Method m : cd.getMethods()) {
                    if (m.getName().equals("buildRootScreen") || m.getName().equals("resolvePatchVersion")) {
                        System.out.println("Method: " + m.getName());
                        if (m.getImplementation() != null) {
                            for (Instruction ins : m.getImplementation().getInstructions()) {
                                String refStr = "";
                                if (ins instanceof ReferenceInstruction) {
                                    refStr = " ref=" + ((ReferenceInstruction) ins).getReference();
                                }
                                System.out.println("  " + ins.getOpcode().name + " " + refStr);
                            }
                        }
                    }
                }
            }
        }
    }
}
