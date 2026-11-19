package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.DexFile;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction;
import com.android.tools.smali.dexlib2.iface.reference.StringReference;

import java.io.File;

public class InspectGboardSettings {
    public static void main(String[] args) throws Exception {
        File dexFile = new File("02-MY-KEYBOARD/scratch/classes_patched.dex");
        DexFile dex = DexFileFactory.loadDexFile(dexFile, Opcodes.getDefault());

        for (ClassDef cd : dex.getClasses()) {
            if (cd.getType().contains("GboardPatchesSettingsActivity") || cd.getType().contains("QwertonPrivacyConfig")) {
                System.out.println("Class: " + cd.getType());
                for (Method m : cd.getMethods()) {
                    if (m.getImplementation() != null) {
                        for (Instruction ins : m.getImplementation().getInstructions()) {
                            if (ins instanceof ReferenceInstruction) {
                                var ref = ((ReferenceInstruction) ins).getReference();
                                if (ref instanceof StringReference) {
                                    String str = ((StringReference) ref).getString();
                                    if (str.contains("Code Motion") || str.contains("tcode") || str.contains("Version") || str.contains("PixelBoard")) {
                                        System.out.println("  " + m.getName() + " -> \"" + str + "\"");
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
