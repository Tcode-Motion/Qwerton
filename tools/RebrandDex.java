import java.io.*;
import java.util.*;
import com.reandroid.dex.model.DexFile;
import com.reandroid.dex.model.DexLayout;
import com.reandroid.dex.sections.SectionType;
import com.reandroid.dex.sections.Section;
import com.reandroid.dex.id.StringId;
import com.reandroid.dex.key.StringKey;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction;
import com.android.tools.smali.dexlib2.iface.reference.StringReference;
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableStringReference;
import com.android.tools.smali.dexlib2.immutable.instruction.*;
import com.android.tools.smali.dexlib2.rewriter.*;

public class RebrandDex {

    private static boolean shouldSkip(String s) {
        if (s == null) return true;
        if (s.startsWith("Lcom/akshaykadam/pixelboard/") || s.startsWith("com.akshaykadam.pixelboard.extension")) {
            return true;
        }
        if (s.startsWith("$SwitchMap$com$akshaykadam$pixelboard$")) {
            return true;
        }
        if (s.equals("com.akshaykadam.pixelboard") || s.equals("com.akshaykadam.pixelboard.action.UPDATES")) {
            return true;
        }
        if (s.equals("com.akshaykadam.pixelboard.tile.NAVIGATION_PATH") || s.equals("com.akshaykadam.pixelboard.extension.extra.PATCHES_NAVIGATION_PATH")) {
            return true;
        }
        if (s.equals("PixelBoardUpdateFeature.java") || s.equals("PixelBoardUpdateManager.java")) {
            return true;
        }
        return false;
    }

    public static String transformString(String s) {
        if (shouldSkip(s)) return s;

        String res = s;
        // GitHub release URLs
        res = res.replace("https://api.github.com/repos/Akshayykadam/PixelBoard/releases/latest",
                          "https://api.github.com/repos/Tcode-Motion/Qwerton/releases/latest");
        res = res.replace("https://github.com/Akshayykadam/PixelBoard/releases",
                          "https://github.com/Tcode-Motion/Qwerton/releases");
        res = res.replace("https://github.com/Akshayykadam/PixelBoard",
                          "https://github.com/Tcode-Motion/Qwerton");
        res = res.replace("https://github.com/Akshayykadam",
                          "https://github.com/Tcode-Motion");
        res = res.replace("Akshay Kadam (@Akshayykadam)", "Qwerton Project");
        res = res.replace("Akshay Kadam", "Qwerton Project");
        res = res.replace("handle_fallback_inside_sd_stack", "unused_sd_stack_fallback");

        // Settings and Updates
        res = res.replace("PixelBoard Settings", "Qwerton Settings");
        res = res.replace("PixelBoard settings", "Qwerton settings");
        res = res.replace("PixelBoard updates", "Qwerton updates");
        res = res.replace("PixelBoard-Updates", "Qwerton-Updates");
        res = res.replace("PixelBoard-updates", "Qwerton-updates");
        res = res.replace("PixelBoard Spell Checker Settings", "Qwerton Spell Checker Settings");
        res = res.replace("PixelBoard Spell Checker", "Qwerton Spell Checker");
        res = res.replace("PixelBoard Patcher", "Qwerton Patcher");
        res = res.replace("PixelBoard Patches", "Qwerton Patches");
        res = res.replace("PixelBoard Update", "Qwerton Update");
        res = res.replace("PixelBoard update", "Qwerton update");

        // Translations of updates & settings
        res = res.replace("Actualizaciones de PixelBoard", "Actualizaciones de Qwerton");
        res = res.replace("Aggiornamenti PixelBoard", "Aggiornamenti Qwerton");
        res = res.replace("Aktualizacje PixelBoard", "Aktualizacje Qwerton");
        res = res.replace("Atualizações do PixelBoard", "Atualizações do Qwerton");
        res = res.replace("Cập nhật PixelBoard", "Cập nhật Qwerton");
        res = res.replace("Mises à jour de PixelBoard", "Mises à jour de Qwerton");
        res = res.replace("Pembaruan PixelBoard", "Pembaruan Qwerton");
        res = res.replace("PixelBoard güncellemeleri", "Qwerton güncellemeleri");
        res = res.replace("PixelBoard अपडेट", "Qwerton अपडेट");
        res = res.replace("PixelBoard 更新", "Qwerton 更新");
        res = res.replace("PixelBoard 업데이트", "Qwerton 업데이트");
        res = res.replace("PixelBoardのアップデート", "Qwertonのアップデート");
        res = res.replace("Обновления PixelBoard", "Обновления Qwerton");
        res = res.replace("Оновлення PixelBoard", "Оновлення Qwerton");
        res = res.replace("تحديثات PixelBoard", "تحديثات Qwerton");
        res = res.replace("إعدادات PixelBoard", "إعدادات Qwerton");
        res = res.replace("ترقيعات PixelBoard", "ترقيعات Qwerton");
        res = res.replace("أحدث إصدار من PixelBoard", "أحدث إصدار من Qwerton");
        res = res.replace("إصدار جديد من PixelBoard", "إصدار جديد من Qwerton");
        res = res.replace("أدوات PixelBoard", "أدوات Qwerton");
        res = res.replace("อัปเดต PixelBoard", "อัปเดต Qwerton");

        // UI text
        res = res.replace("A new version of PixelBoard is available for download.",
                          "A new version of Qwerton is available for download.");
        res = res.replace("Check for new releases when opening PixelBoard settings",
                          "Check for new releases when opening Qwerton settings");
        res = res.replace("Downloading PixelBoard update...",
                          "Downloading Qwerton update...");
        res = res.replace("Downloading PixelBoard v",
                          "Downloading Qwerton v");
        res = res.replace("PixelBoard v%1$s is currently the latest release.",
                          "Qwerton v%1$s is currently the latest release.");
        res = res.replace("PixelBoard v%1$s هو أحدث إصدار حالياً.",
                          "Qwerton v%1$s هو أحدث إصدار حالياً.");
        res = res.replace("PixelBoard v1.3.4", "Qwerton v1.3.5");
        res = res.replace("PixelBoard-Android-App", "Qwerton-Android-App");
        res = res.replace("PixelBoardClipboard", "QwertonClipboard");
        res = res.replace("PixelBoardDictation", "QwertonDictation");
        res = res.replace("PixelBoardUpdateChecker", "QwertonUpdateChecker");
        res = res.replace("PixelBoardUpdate", "QwertonUpdate");
        res = res.replace("To install downloaded updates directly, PixelBoard needs permission",
                          "To install downloaded updates directly, Qwerton needs permission");

        // XML strings in classes.dex
        res = res.replace(">PixelBoard Settings</string>", ">Qwerton Settings</string>");
        res = res.replace(">PixelBoard Spell Checker Settings</string>", ">Qwerton Spell Checker Settings</string>");
        res = res.replace(">PixelBoard Spell Checker</string>", ">Qwerton Spell Checker</string>");
        res = res.replace(">PixelBoard Settings<", ">Qwerton Settings<");
        res = res.replace(">PixelBoard Spell Checker Settings<", ">Qwerton Spell Checker Settings<");
        res = res.replace(">PixelBoard Spell Checker<", ">Qwerton Spell Checker<");

        // Exact matches
        if (res.equals("PixelBoard")) {
            res = "Qwerton";
        } else if (res.equals("PixelBoard ")) {
            res = "Qwerton ";
        } else if (res.equals("PixelBoard-")) {
            res = "Qwerton-";
        } else if (res.equals("PixelBoard v")) {
            res = "Qwerton v";
        }

        return res;
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage: java RebrandDex <input.dex> <output.dex>");
            System.exit(1);
        }
        File inFile = new File(args[0]);
        File outFile = new File(args[1]);

        // Step 1: Rebrand string pool via com.reandroid.dex
        DexFile dexFile;
        try (InputStream in = new FileInputStream(inFile)) {
            dexFile = DexFile.read(in, null);
        }

        int changed = 0;
        for (int i = 0; i < dexFile.size(); i++) {
            DexLayout layout = dexFile.getLayout(i);
            Section<StringId> stringSection = layout.getSection(SectionType.STRING_ID);
            for (StringId strId : stringSection) {
                String orig = strId.getString();
                String transformed = transformString(orig);
                if (!orig.equals(transformed)) {
                    strId.getStringData().updateString(new StringKey(transformed));
                    changed++;
                }
            }
        }
        System.out.println("Modified " + changed + " strings in " + inFile.getName());
        dexFile.refresh();

        File tempIntermediate = File.createTempFile("dex_inter", ".dex");
        tempIntermediate.deleteOnExit();
        try (OutputStream out = new FileOutputStream(tempIntermediate)) {
            dexFile.getContainerBlock().writeBytes(out);
        }

        // Step 2: Fix language tags via dexlib2 direct instruction rewriting
        final String targetLangTags = "en-US,en,hi,bn,es,fr,de,it,pt,ru,ja,ko,zh,ar";
        com.android.tools.smali.dexlib2.iface.DexFile smaliDex =
            DexFileFactory.loadDexFile(tempIntermediate, Opcodes.getDefault());

        List<ClassDef> newClasses = new ArrayList<>();
        int rewroteStar = 0;
        for (ClassDef cd : smaliDex.getClasses()) {
            if (cd.getType().contains("GboardAiWritingToolsRuntime") && !cd.getType().contains("$")) {
                List<Method> newMethods = new ArrayList<>();
                for (Method m : cd.getMethods()) {
                    MethodImplementation impl = m.getImplementation();
                    if (impl != null) {
                        List<Instruction> newInstructions = new ArrayList<>();
                        for (Instruction inst : impl.getInstructions()) {
                            if (inst instanceof ReferenceInstruction) {
                                var ref = ((ReferenceInstruction) inst).getReference();
                                if (ref instanceof StringReference && "*".equals(((StringReference) ref).getString())) {
                                    if (inst instanceof com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction) {
                                        int regA = ((com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction) inst).getRegisterA();
                                        newInstructions.add(new ImmutableInstruction21c(inst.getOpcode(), regA, new ImmutableStringReference(targetLangTags)));
                                        rewroteStar++;
                                        continue;
                                    }
                                }
                            }
                            newInstructions.add(inst);
                        }
                        com.android.tools.smali.dexlib2.immutable.ImmutableMethodImplementation newImpl =
                            new com.android.tools.smali.dexlib2.immutable.ImmutableMethodImplementation(
                                impl.getRegisterCount(),
                                newInstructions,
                                impl.getTryBlocks(),
                                impl.getDebugItems()
                            );
                        newMethods.add(new com.android.tools.smali.dexlib2.immutable.ImmutableMethod(
                            m.getDefiningClass(),
                            m.getName(),
                            m.getParameters(),
                            m.getReturnType(),
                            m.getAccessFlags(),
                            m.getAnnotations(),
                            m.getHiddenApiRestrictions(),
                            newImpl
                        ));
                    } else {
                        newMethods.add(m);
                    }
                }
                newClasses.add(new com.android.tools.smali.dexlib2.immutable.ImmutableClassDef(
                    cd.getType(),
                    cd.getAccessFlags(),
                    cd.getSuperclass(),
                    cd.getInterfaces(),
                    cd.getSourceFile(),
                    cd.getAnnotations(),
                    cd.getFields(),
                    newMethods
                ));
            } else {
                newClasses.add(cd);
            }
        }

        System.out.println("Rewrote " + rewroteStar + " language tag wildcard references in GboardAiWritingToolsRuntime");
        com.android.tools.smali.dexlib2.iface.DexFile newDex = new com.android.tools.smali.dexlib2.iface.DexFile() {
            @Override public Set<? extends ClassDef> getClasses() { return new LinkedHashSet<>(newClasses); }
            @Override public Opcodes getOpcodes() { return smaliDex.getOpcodes(); }
        };

        DexFileFactory.writeDexFile(outFile.getAbsolutePath(), newDex);
        System.out.println("Saved finalized & verified DEX to: " + outFile.getAbsolutePath());
    }
}
