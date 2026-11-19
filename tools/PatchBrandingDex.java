package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.DexFile;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction;
import com.android.tools.smali.dexlib2.iface.reference.StringReference;
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableStringReference;
import com.android.tools.smali.dexlib2.rewriter.DexRewriter;
import com.android.tools.smali.dexlib2.rewriter.InstructionRewriter;
import com.android.tools.smali.dexlib2.rewriter.Rewriter;
import com.android.tools.smali.dexlib2.rewriter.RewriterModule;
import com.android.tools.smali.dexlib2.rewriter.Rewriters;
import com.android.tools.smali.dexlib2.writer.io.FileDataStore;
import com.android.tools.smali.dexlib2.writer.pool.DexPool;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class PatchBrandingDex {
    public static void main(String[] args) throws Exception {
        File inputFile = new File("02-MY-KEYBOARD/scratch/classes_patched.dex");
        File outputFile = new File("02-MY-KEYBOARD/scratch/classes_patched.dex");

        Opcodes opcodes = Opcodes.getDefault();
        DexFile dex = DexFileFactory.loadDexFile(inputFile, opcodes);

        Map<String, String> replacements = new HashMap<>();
        replacements.put("Developed by T Code Motion", "Developed by Tanmoy Majumder");
        replacements.put("T Code Motion", "Tanmoy Majumder");
        replacements.put("tcodemotion@gmail.com", "majumdertanmoy510@gmail.com");
        replacements.put("mailto:tcodemotion@gmail.com", "mailto:majumdertanmoy510@gmail.com");
        replacements.put("Email copied: tcodemotion@gmail.com", "Email copied: majumdertanmoy510@gmail.com");
        replacements.put("PixelBoard v1.3.4", "Qwerton v1.0.1");
        replacements.put("PixelBoard 1.0.1", "Qwerton 1.0.1");
        replacements.put("PixelBoard ", "Qwerton ");
        replacements.put("1.3.5", "1.0.1 (Build 2)");
        replacements.put("1.3.4", "1.0.1 (Build 2)");
        replacements.put("Version ", "v1.0.1 (Build 2) \u2022 Base: ");
        replacements.put("Developer Contact", "Lead Developer: Tanmoy Majumder");
        replacements.put("https://github.com/Tcode-Motion", "https://github.com/Tcode-Motion/Qwerton");

        DexRewriter rewriter = new DexRewriter(new RewriterModule() {
            @Override
            public Rewriter<Instruction> getInstructionRewriter(Rewriters rewriters) {
                return new InstructionRewriter(rewriters) {
                    @Override
                    public Instruction rewrite(Instruction instruction) {
                        if (instruction instanceof ReferenceInstruction) {
                            var ref = ((ReferenceInstruction) instruction).getReference();
                            if (ref instanceof StringReference) {
                                String orig = ((StringReference) ref).getString();
                                if (replacements.containsKey(orig)) {
                                    String target = replacements.get(orig);
                                    System.out.println("Rewriting string in instruction: \"" + orig + "\" -> \"" + target + "\"");
                                    return replaceStringReference(instruction, target);
                                }
                            }
                        }
                        return super.rewrite(instruction);
                    }
                };
            }
        });

        DexFile rewrittenDex = rewriter.getDexFileRewriter().rewrite(dex);

        DexPool pool = new DexPool(opcodes);
        for (ClassDef cd : rewrittenDex.getClasses()) {
            pool.internClass(cd);
        }

        File tmpOut = new File("02-MY-KEYBOARD/scratch/classes_patched_branding.dex");
        pool.writeTo(new FileDataStore(tmpOut));
        System.out.println("Written rewritten dex: " + tmpOut.getAbsolutePath() + " (" + tmpOut.length() + " bytes)");
        
        // Replace classes_patched.dex
        if (tmpOut.renameTo(outputFile) || (outputFile.delete() && tmpOut.renameTo(outputFile))) {
            System.out.println("Successfully updated classes_patched.dex!");
        } else {
            System.out.println("Manual copy needed.");
        }
    }

    private static Instruction replaceStringReference(Instruction orig, String newStr) {
        try {
            String opcodeName = orig.getOpcode().name;
            var newRef = new ImmutableStringReference(newStr);
            if (opcodeName.equals("const-string")) {
                var c = (com.android.tools.smali.dexlib2.iface.instruction.formats.Instruction21c) orig;
                return new com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction21c(
                        orig.getOpcode(), c.getRegisterA(), newRef);
            } else if (opcodeName.equals("const-string/jumbo")) {
                var c = (com.android.tools.smali.dexlib2.iface.instruction.formats.Instruction31c) orig;
                return new com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction31c(
                        orig.getOpcode(), c.getRegisterA(), newRef);
            }
        } catch (Throwable t) {
            t.printStackTrace();
        }
        return orig;
    }
}
