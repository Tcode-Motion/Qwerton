package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.reference.StringReference;
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction;
import java.io.File;
import java.util.zip.ZipFile;
import java.util.zip.ZipEntry;

public class SearchOcr {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        try (ZipFile zf = new ZipFile(apkFile)) {
            for (int i = 1; i <= 10; i++) {
                String entryName = i == 1 ? "classes.dex" : "classes" + i + ".dex";
                ZipEntry entry = zf.getEntry(entryName);
                if (entry == null) continue;
                System.out.println("Checking " + entryName);
                try {
                    var smaliDex = DexFileFactory.loadDexEntry(apkFile, entryName, true, Opcodes.getDefault());
                    for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
                        for (Method m : cd.getMethods()) {
                            MethodImplementation impl = m.getImplementation();
                            if (impl != null) {
                                for (Instruction inst : impl.getInstructions()) {
                                    if (inst instanceof ReferenceInstruction) {
                                        var ref = ((ReferenceInstruction) inst).getReference();
                                        if (ref instanceof StringReference) {
                                            String s = ((StringReference) ref).getString();
                                            if (s.contains("OcrCapture") || s.contains("processBitmap") || s.contains("enabled_ocr_language_tags") || s.contains("Text recognizer task")) {
                                                System.out.println("Found string \"" + s + "\" in " + cd.getType() + "->" + m.getName());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    System.err.println("Error on " + entryName + ": " + e);
                }
            }
        }
    }
}
