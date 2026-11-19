package com.akshaykadam.pixelboard.extension.settings;

final class GboardSettingsTextCatalog {
    private GboardSettingsTextCatalog() {}

    static String template(int resId, String languageTag) {
        switch (resId) {
            case 0x7f030002: // gboard_patches_activity_title
                if ("es".equals(languageTag)) return "Ajustes avanzados";
                if ("fr".equals(languageTag)) return "Paramètres avancés";
                if ("de".equals(languageTag)) return "Erweiterte Einstellungen";
                if ("it".equals(languageTag)) return "Impostazioni avanzate";
                if ("pt".equals(languageTag)) return "Configurações avançadas";
                if ("ru".equals(languageTag)) return "Расширенные настройки";
                if ("hi".equals(languageTag)) return "उन्नत सेटिंग्स";
                if ("ja".equals(languageTag)) return "詳細設定";
                if ("ko".equals(languageTag)) return "고급 설정";
                if ("zh".equals(languageTag)) return "高级设置";
                if ("ar".equals(languageTag)) return "الإعدادات المتقدمة";
                if ("in".equals(languageTag)) return "Setelan lanjutan";
                if ("tr".equals(languageTag)) return "Gelişmiş ayarlar";
                if ("vi".equals(languageTag)) return "Cài đặt nâng cao";
                if ("pl".equals(languageTag)) return "Ustawienia zaawansowane";
                if ("nl".equals(languageTag)) return "Geavanceerde instellingen";
                if ("th".equals(languageTag)) return "การตั้งค่าขั้นสูง";
                if ("uk".equals(languageTag)) return "Розширені налаштування";
                return "Qwerton Settings";
            case 0x7f030065: // gboard_patches_header_badge
                if ("ar".equals(languageTag)) return "Gboard";
                return "Qwerton";
            case 0x7f030067: // gboard_patches_header_title
                if ("es".equals(languageTag)) return "Ajustes avanzados";
                if ("fr".equals(languageTag)) return "Paramètres avancés";
                if ("de".equals(languageTag)) return "Erweiterte Einstellungen";
                if ("it".equals(languageTag)) return "Impostazioni avanzate";
                if ("pt".equals(languageTag)) return "Configurações avançadas";
                if ("ru".equals(languageTag)) return "Расширенные настройки";
                if ("hi".equals(languageTag)) return "उन्नत सेटिंग्स";
                if ("ja".equals(languageTag)) return "詳細設定";
                if ("ko".equals(languageTag)) return "고급 설정";
                if ("zh".equals(languageTag)) return "高级设置";
                if ("ar".equals(languageTag)) return "الإعدادات المتقدمة";
                if ("in".equals(languageTag)) return "Setelan lanjutan";
                if ("tr".equals(languageTag)) return "Gelişmiş ayarlar";
                if ("vi".equals(languageTag)) return "Cài đặt nâng cao";
                if ("pl".equals(languageTag)) return "Ustawienia zaawansowane";
                if ("nl".equals(languageTag)) return "Geavanceerde instellingen";
                if ("th".equals(languageTag)) return "การตั้งค่าขั้นสูง";
                if ("uk".equals(languageTag)) return "Розширені налаштування";
                return "Qwerton Settings";
            case 0x7f030066: // gboard_patches_header_summary
                return "";
            case 0x7f030071: // gboard_patches_preview_label
                if ("es".equals(languageTag)) return "Vista previa";
                if ("fr".equals(languageTag)) return "Aperçu";
                if ("de".equals(languageTag)) return "Vorschau";
                if ("it".equals(languageTag)) return "Anteprima";
                if ("pt".equals(languageTag)) return "Prévia";
                if ("ru".equals(languageTag)) return "Предпросмотр";
                if ("hi".equals(languageTag)) return "पूर्वावलोकन";
                if ("ja".equals(languageTag)) return "プレビュー";
                if ("ko".equals(languageTag)) return "미리보기";
                if ("zh".equals(languageTag)) return "预览";
                if ("ar".equals(languageTag)) return "معاينة";
                if ("in".equals(languageTag)) return "Pratinjau";
                if ("tr".equals(languageTag)) return "Önizleme";
                if ("vi".equals(languageTag)) return "Xem trước";
                if ("pl".equals(languageTag)) return "Podgląd";
                if ("nl".equals(languageTag)) return "Voorbeeld";
                if ("th".equals(languageTag)) return "ดูตัวอย่าง";
                if ("uk".equals(languageTag)) return "Попередній перегляд";
                return "Preview";
            case 0x7f03004c: // gboard_patches_current_value_label
                if ("es".equals(languageTag)) return "Actual";
                if ("fr".equals(languageTag)) return "Actuel";
                if ("de".equals(languageTag)) return "Aktuell";
                if ("it".equals(languageTag)) return "Attuale";
                if ("pt".equals(languageTag)) return "Atual";
                if ("ru".equals(languageTag)) return "Текущее";
                if ("hi".equals(languageTag)) return "वर्तमान";
                if ("ja".equals(languageTag)) return "現在";
                if ("ko".equals(languageTag)) return "현재";
                if ("zh".equals(languageTag)) return "当前";
                if ("ar".equals(languageTag)) return "الحالي";
                if ("in".equals(languageTag)) return "Saat ini";
                if ("tr".equals(languageTag)) return "Mevcut";
                if ("vi".equals(languageTag)) return "Hiện tại";
                if ("pl".equals(languageTag)) return "Bieżące";
                if ("nl".equals(languageTag)) return "Huidig";
                if ("th".equals(languageTag)) return "ปัจจุบัน";
                if ("uk".equals(languageTag)) return "Поточний";
                return "Current";
            case 0x7f03004b: // gboard_patches_confirm_action
                if ("es".equals(languageTag)) return "Confirmar";
                if ("fr".equals(languageTag)) return "Confirmer";
                if ("de".equals(languageTag)) return "Bestätigen";
                if ("it".equals(languageTag)) return "Conferma";
                if ("pt".equals(languageTag)) return "Confirmar";
                if ("ru".equals(languageTag)) return "Подтвердить";
                if ("hi".equals(languageTag)) return "पुष्टि करें";
                if ("ja".equals(languageTag)) return "確認";
                if ("ko".equals(languageTag)) return "확인";
                if ("zh".equals(languageTag)) return "确认";
                if ("ar".equals(languageTag)) return "تأكيد";
                if ("in".equals(languageTag)) return "Konfirmasi";
                if ("tr".equals(languageTag)) return "Onayla";
                if ("vi".equals(languageTag)) return "Xác nhận";
                if ("pl".equals(languageTag)) return "Potwierdź";
                if ("nl".equals(languageTag)) return "Bevestigen";
                if ("th".equals(languageTag)) return "ยืนยัน";
                if ("uk".equals(languageTag)) return "Підтвердити";
                return "Confirm";
            case 0x7f030051: // gboard_patches_dialog_cancel
                if ("es".equals(languageTag)) return "Cancelar";
                if ("fr".equals(languageTag)) return "Annuler";
                if ("de".equals(languageTag)) return "Abbrechen";
                if ("it".equals(languageTag)) return "Annulla";
                if ("pt".equals(languageTag)) return "Cancelar";
                if ("ru".equals(languageTag)) return "Отмена";
                if ("hi".equals(languageTag)) return "रद्द करें";
                if ("ja".equals(languageTag)) return "キャンセル";
                if ("ko".equals(languageTag)) return "취소";
                if ("zh".equals(languageTag)) return "取消";
                if ("ar".equals(languageTag)) return "إلغاء";
                if ("in".equals(languageTag)) return "Batal";
                if ("tr".equals(languageTag)) return "İptal";
                if ("vi".equals(languageTag)) return "Hủy";
                if ("pl".equals(languageTag)) return "Anuluj";
                if ("nl".equals(languageTag)) return "Annuleren";
                if ("th".equals(languageTag)) return "ยกเลิก";
                if ("uk".equals(languageTag)) return "Скасувати";
                return "Cancel";
            case 0x7f030055: // gboard_patches_dialog_save
                if ("es".equals(languageTag)) return "Guardar";
                if ("fr".equals(languageTag)) return "Enregistrer";
                if ("de".equals(languageTag)) return "Speichern";
                if ("it".equals(languageTag)) return "Salva";
                if ("pt".equals(languageTag)) return "Salvar";
                if ("ru".equals(languageTag)) return "Сохранить";
                if ("hi".equals(languageTag)) return "सहेजें";
                if ("ja".equals(languageTag)) return "保存";
                if ("ko".equals(languageTag)) return "저장";
                if ("zh".equals(languageTag)) return "保存";
                if ("ar".equals(languageTag)) return "حفظ";
                if ("in".equals(languageTag)) return "Simpan";
                if ("tr".equals(languageTag)) return "Kaydet";
                if ("vi".equals(languageTag)) return "Lưu";
                if ("pl".equals(languageTag)) return "Zapisz";
                if ("nl".equals(languageTag)) return "Opslaan";
                if ("th".equals(languageTag)) return "บันทึก";
                if ("uk".equals(languageTag)) return "Зберегти";
                return "Save";
            case 0x7f030052: // gboard_patches_dialog_close
                if ("es".equals(languageTag)) return "Cerrar";
                if ("fr".equals(languageTag)) return "Fermer";
                if ("de".equals(languageTag)) return "Schließen";
                if ("it".equals(languageTag)) return "Chiudi";
                if ("pt".equals(languageTag)) return "Fechar";
                if ("ru".equals(languageTag)) return "Закрыть";
                if ("hi".equals(languageTag)) return "बंद करें";
                if ("ja".equals(languageTag)) return "閉じる";
                if ("ko".equals(languageTag)) return "닫기";
                if ("zh".equals(languageTag)) return "关闭";
                if ("ar".equals(languageTag)) return "إغلاق";
                if ("in".equals(languageTag)) return "Tutup";
                if ("tr".equals(languageTag)) return "Kapat";
                if ("vi".equals(languageTag)) return "Đóng";
                if ("pl".equals(languageTag)) return "Zamknij";
                if ("nl".equals(languageTag)) return "Sluiten";
                if ("th".equals(languageTag)) return "ปิด";
                if ("uk".equals(languageTag)) return "Закрити";
                return "Close";
            case 0x7f030068: // gboard_patches_keyboard_preview_action
                if ("ar".equals(languageTag)) return "فتح لوحة المفاتيح";
                return "Open keyboard";
            case 0x7f03006a: // gboard_patches_keyboard_preview_title
                if ("ar".equals(languageTag)) return "ترقيعات Gboard";
                return "Gboard Patches";
            case 0x7f030069: // gboard_patches_keyboard_preview_input_accessibility
                if ("ar".equals(languageTag)) return "حقل اختبار لوحة المفاتيح";
                return "Keyboard test field";
            case 0x7f030053: // gboard_patches_dialog_error_positive
                if ("ar".equals(languageTag)) return "يُرجى إدخال رقم موجب.";
                return "Enter a positive number.";
            case 0x7f030054: // gboard_patches_dialog_error_save_failed
                if ("ar".equals(languageTag)) return "تعذّر حفظ الإعداد.";
                return "Failed to save setting.";
            case 0x7f03007a: // gboard_patches_section_preferences
                if ("es".equals(languageTag)) return "Preferencias";
                if ("fr".equals(languageTag)) return "Préférences";
                if ("de".equals(languageTag)) return "Einstellungen";
                if ("it".equals(languageTag)) return "Preferenze";
                if ("pt".equals(languageTag)) return "Preferências";
                if ("ru".equals(languageTag)) return "Настройки";
                if ("hi".equals(languageTag)) return "प्राथमिकताएं";
                if ("ja".equals(languageTag)) return "設定";
                if ("ko".equals(languageTag)) return "환경설정";
                if ("zh".equals(languageTag)) return "偏好设置";
                if ("ar".equals(languageTag)) return "التفضيلات";
                if ("in".equals(languageTag)) return "Preferensi";
                if ("tr".equals(languageTag)) return "Tercihler";
                if ("vi".equals(languageTag)) return "Tùy chọn";
                if ("pl".equals(languageTag)) return "Preferencje";
                if ("nl".equals(languageTag)) return "Voorkeuren";
                if ("th".equals(languageTag)) return "ค่ากำหนด";
                if ("uk".equals(languageTag)) return "Налаштування";
                return "Preferences";
            case 0x7f030079: // gboard_patches_section_features
                if ("es".equals(languageTag)) return "Funciones";
                if ("fr".equals(languageTag)) return "Fonctionnalités";
                if ("de".equals(languageTag)) return "Funktionen";
                if ("it".equals(languageTag)) return "Funzionalità";
                if ("pt".equals(languageTag)) return "Recursos";
                if ("ru".equals(languageTag)) return "Функции";
                if ("hi".equals(languageTag)) return "सुविधाएं";
                if ("ja".equals(languageTag)) return "機能";
                if ("ko".equals(languageTag)) return "기능";
                if ("zh".equals(languageTag)) return "功能";
                if ("ar".equals(languageTag)) return "الميزات";
                if ("in".equals(languageTag)) return "Fitur";
                if ("tr".equals(languageTag)) return "Özellikler";
                if ("vi".equals(languageTag)) return "Tính năng";
                if ("pl".equals(languageTag)) return "Funkcje";
                if ("nl".equals(languageTag)) return "Functies";
                if ("th".equals(languageTag)) return "ฟีเจอร์";
                if ("uk".equals(languageTag)) return "Функції";
                return "Features & Enhancements";
            case 0x7f030078: // gboard_patches_section_about
                if ("es".equals(languageTag)) return "Acerca de";
                if ("fr".equals(languageTag)) return "À propos";
                if ("de".equals(languageTag)) return "Über";
                if ("it".equals(languageTag)) return "Informazioni";
                if ("pt".equals(languageTag)) return "Sobre";
                if ("ru".equals(languageTag)) return "О приложении";
                if ("hi".equals(languageTag)) return "के बारे में";
                if ("ja".equals(languageTag)) return "アプリ情報";
                if ("ko".equals(languageTag)) return "정보";
                if ("zh".equals(languageTag)) return "关于";
                if ("ar".equals(languageTag)) return "حول";
                if ("in".equals(languageTag)) return "Tentang";
                if ("tr".equals(languageTag)) return "Hakkında";
                if ("vi".equals(languageTag)) return "Giới thiệu";
                if ("pl".equals(languageTag)) return "Informacje";
                if ("nl".equals(languageTag)) return "Over";
                if ("th".equals(languageTag)) return "เกี่ยวกับ";
                if ("uk".equals(languageTag)) return "Про додаток";
                return "About Qwerton";
            case 0x7f030000: // gboard_patches_about_author_title
                if ("es".equals(languageTag)) return "Autor";
                if ("fr".equals(languageTag)) return "Auteur";
                if ("de".equals(languageTag)) return "Autor";
                if ("it".equals(languageTag)) return "Autore";
                if ("pt".equals(languageTag)) return "Autor";
                if ("ru".equals(languageTag)) return "Автор";
                if ("hi".equals(languageTag)) return "लेखक";
                if ("ja".equals(languageTag)) return "作成者";
                if ("ko".equals(languageTag)) return "작성자";
                if ("zh".equals(languageTag)) return "作者";
                if ("ar".equals(languageTag)) return "المؤلف";
                if ("in".equals(languageTag)) return "Penulis";
                if ("tr".equals(languageTag)) return "Geliştirici";
                if ("vi".equals(languageTag)) return "Tác giả";
                if ("pl".equals(languageTag)) return "Autor";
                if ("nl".equals(languageTag)) return "Auteur";
                if ("th".equals(languageTag)) return "ผู้สร้าง";
                if ("uk".equals(languageTag)) return "Автор";
                return "Lead Developer";
            case 0x7f030001: // gboard_patches_about_patch_version_title
                if ("es".equals(languageTag)) return "Versión del parche";
                if ("fr".equals(languageTag)) return "Version du patch";
                if ("de".equals(languageTag)) return "Patch-Version";
                if ("it".equals(languageTag)) return "Versione patch";
                if ("pt".equals(languageTag)) return "Versão do patch";
                if ("ru".equals(languageTag)) return "Версия патча";
                if ("hi".equals(languageTag)) return "पैच संस्करण";
                if ("ja".equals(languageTag)) return "パッチバージョン";
                if ("ko".equals(languageTag)) return "패치 버전";
                if ("zh".equals(languageTag)) return "补丁版本";
                if ("ar".equals(languageTag)) return "إصدار الترقيع";
                if ("in".equals(languageTag)) return "Versi Patch";
                if ("tr".equals(languageTag)) return "Yama Sürümü";
                if ("vi".equals(languageTag)) return "Phiên bản bản vá";
                if ("pl".equals(languageTag)) return "Wersja łatki";
                if ("nl".equals(languageTag)) return "Patchversie";
                if ("th".equals(languageTag)) return "เวอร์ชันแพตช์";
                if ("uk".equals(languageTag)) return "Версія патча";
                return "App Version";
            case 0x7f030057: // gboard_patches_error_header_title
                if ("ar".equals(languageTag)) return "الميزة غير متوفرة";
                return "Feature unavailable";
            case 0x7f030056: // gboard_patches_error_header_summary
                if ("ar".equals(languageTag)) return "تعذّر تحميل صفحة الإعدادات هذه وتم تعطيلها بأمان.";
                return "This settings page failed to load and was safely disabled.";
            case 0x7f030059: // gboard_patches_error_row_title
                if ("ar".equals(languageTag)) return "تعذّر تحميل الميزة";
                return "Unable to load feature";
            case 0x7f030058: // gboard_patches_error_row_summary
                if ("ar".equals(languageTag)) return "ظل التطبيق المضيف يعمل. أعد فتح إعدادات لوحة المفاتيح وحاول مجدداً.";
                return "The host app stayed alive. Reopen Keyboard settings and try again.";
            case 0x7f03005b: // gboard_patches_fatal_fallback_title
                if ("ar".equals(languageTag)) return "الترقيعات غير متوفرة مؤقتاً";
                return "Patches temporarily unavailable";
            case 0x7f03005a: // gboard_patches_fatal_fallback_summary
                if ("ar".equals(languageTag)) return "حدث خطأ داخلي في هذه الشاشة وتم تعطيلها بأمان، مع بقاء Gboard قيد التشغيل. أعد فتح الإعدادات وحاول مجدداً.";
                return "This screen hit an internal error and was safely disabled. Gboard stays alive. Reopen settings and try again.";
            case 0x7f030072: // gboard_patches_preview_load_failed
                if ("ar".equals(languageTag)) return "تعذّر تحميل وسائط المعاينة.";
                return "Failed to load preview media.";
            case 0x7f030070: // gboard_patches_navigate_up
                if ("es".equals(languageTag)) return "Desplazarse hacia arriba";
                if ("fr".equals(languageTag)) return "Revenir en haut";
                if ("de".equals(languageTag)) return "Nach oben";
                if ("it".equals(languageTag)) return "Torna su";
                if ("pt".equals(languageTag)) return "Navegar para cima";
                if ("ru".equals(languageTag)) return "Перейти вверх";
                if ("hi".equals(languageTag)) return "ऊपर जाएं";
                if ("ja".equals(languageTag)) return "上へ移動";
                if ("ko".equals(languageTag)) return "위로 이동";
                if ("zh".equals(languageTag)) return "向上导航";
                if ("ar".equals(languageTag)) return "التنقل إلى أعلى";
                if ("in".equals(languageTag)) return "Navigasi ke atas";
                if ("tr".equals(languageTag)) return "Yukarı git";
                if ("vi".equals(languageTag)) return "Điều hướng lên";
                if ("pl".equals(languageTag)) return "Przejdź wyżej";
                if ("nl".equals(languageTag)) return "Omhoog navigeren";
                if ("th".equals(languageTag)) return "นำทางขึ้น";
                if ("uk".equals(languageTag)) return "Вгору";
                return "Navigate up";
            case 0x7f030073: // gboard_patches_restart_action
                if ("es".equals(languageTag)) return "Reiniciar Gboard";
                if ("fr".equals(languageTag)) return "Redémarrer Gboard";
                if ("de".equals(languageTag)) return "Gboard neu starten";
                if ("it".equals(languageTag)) return "Riavvia Gboard";
                if ("pt".equals(languageTag)) return "Reiniciar Gboard";
                if ("ru".equals(languageTag)) return "Перезапустить Gboard";
                if ("hi".equals(languageTag)) return "Gboard पुनः आरंभ करें";
                if ("ja".equals(languageTag)) return "Gboardを再起動";
                if ("ko".equals(languageTag)) return "Gboard 다시 시작";
                if ("zh".equals(languageTag)) return "重启 Gboard";
                if ("ar".equals(languageTag)) return "إعادة تشغيل Gboard";
                if ("in".equals(languageTag)) return "Mulai ulang Gboard";
                if ("tr".equals(languageTag)) return "Gboard\\'u yeniden başlat";
                if ("vi".equals(languageTag)) return "Khởi động lại Gboard";
                if ("pl".equals(languageTag)) return "Uruchom ponownie Gboard";
                if ("nl".equals(languageTag)) return "Gboard opnieuw starten";
                if ("th".equals(languageTag)) return "รีสตาร์ท Gboard";
                if ("uk".equals(languageTag)) return "Перезапустити Gboard";
                return "Restart Gboard";
            case 0x7f030075: // gboard_patches_restarting
                if ("es".equals(languageTag)) return "Reiniciando Gboard";
                if ("fr".equals(languageTag)) return "Redémarrage de Gboard";
                if ("de".equals(languageTag)) return "Gboard wird neu gestartet";
                if ("it".equals(languageTag)) return "Riavvio di Gboard";
                if ("pt".equals(languageTag)) return "Reiniciando o Gboard";
                if ("ru".equals(languageTag)) return "Перезапуск Gboard";
                if ("hi".equals(languageTag)) return "Gboard पुनः आरंभ हो रहा है";
                if ("ja".equals(languageTag)) return "Gboardを再起動しています";
                if ("ko".equals(languageTag)) return "Gboard 다시 시작 중";
                if ("zh".equals(languageTag)) return "正在重启 Gboard";
                if ("ar".equals(languageTag)) return "جارٍ إعادة تشغيل Gboard";
                if ("in".equals(languageTag)) return "Memulai ulang Gboard";
                if ("tr".equals(languageTag)) return "Gboard yeniden başlatılıyor";
                if ("vi".equals(languageTag)) return "Đang khởi động lại Gboard";
                if ("pl".equals(languageTag)) return "Ponowne uruchamianie Gboard";
                if ("nl".equals(languageTag)) return "Gboard wordt opnieuw gestart";
                if ("th".equals(languageTag)) return "กำลังรีสตาร์ท Gboard";
                if ("uk".equals(languageTag)) return "Перезапуск Gboard";
                return "Restarting Gboard";
            case 0x7f030099: // gboard_patches_warning_label
                if ("es".equals(languageTag)) return "Advertencia";
                if ("fr".equals(languageTag)) return "Avertissement";
                if ("de".equals(languageTag)) return "Warnung";
                if ("it".equals(languageTag)) return "Avviso";
                if ("pt".equals(languageTag)) return "Aviso";
                if ("ru".equals(languageTag)) return "Предупреждение";
                if ("hi".equals(languageTag)) return "चेतावनी";
                if ("ja".equals(languageTag)) return "警告";
                if ("ko".equals(languageTag)) return "경고";
                if ("zh".equals(languageTag)) return "警告";
                if ("ar".equals(languageTag)) return "تحذير";
                if ("in".equals(languageTag)) return "Peringatan";
                if ("tr".equals(languageTag)) return "Uyarı";
                if ("vi".equals(languageTag)) return "Cảnh báo";
                if ("pl".equals(languageTag)) return "Ostrzeżenie";
                if ("nl".equals(languageTag)) return "Waarschuwing";
                if ("th".equals(languageTag)) return "คำเตือน";
                if ("uk".equals(languageTag)) return "Попередження";
                return "Warning";
            case 0x7f030074: // gboard_patches_restart_failed
                if ("ar".equals(languageTag)) return "تعذّرت إعادة تشغيل Gboard. أعد فتح إعدادات لوحة المفاتيح وحاول مجدداً.";
                return "Gboard could not be restarted. Reopen Keyboard settings and try again.";
            case 0x7f03006f: // gboard_patches_language_title
                if ("ar".equals(languageTag)) return "اللغة";
                return "Language";
            case 0x7f03006c: // gboard_patches_language_summary
                return "";
            case 0x7f03006d: // gboard_patches_language_system_label
                if ("ar".equals(languageTag)) return "الافتراضي للنظام";
                return "System default";
            case 0x7f03006b: // gboard_patches_language_english_label
                if ("ar".equals(languageTag)) return "الإنجليزية";
                return "English";
            case 0x7f03006e: // gboard_patches_language_system_value
                if ("ar".equals(languageTag)) return "الافتراضي للنظام (%1$s)";
                return "System default (%1$s)";
            case 0x7f030061: // gboard_patches_group_ai_voice_title
                if ("ar".equals(languageTag)) return "الذكاء الاصطناعي والصوت";
                return "AI & Voice";
            case 0x7f030060: // gboard_patches_group_ai_voice_summary
                if ("ar".equals(languageTag)) return "أدوات الكتابة بالذكاء الاصطناعي، والكتابة الصوتية المتقدمة، وميكروفون البلوتوث.";
                return "AI writing tools, advanced voice typing, and Bluetooth microphone.";
            case 0x7f030064: // gboard_patches_group_keyboard_header_summary
                return "";
            case 0x7f030063: // gboard_patches_group_keyboard_empty_title
                if ("ar".equals(languageTag)) return "لا تتوفر إعدادات للوحة المفاتيح";
                return "No keyboard settings available";
            case 0x7f030062: // gboard_patches_group_keyboard_empty_summary
                if ("ar".equals(languageTag)) return "لا يتضمن هذا الإصدار أي ميزات لإعدادات لوحة المفاتيح.";
                return "This build does not include any keyboard settings features.";
            case 0x7f03004f: // gboard_patches_developer_options_package_warning_title
                if ("ar".equals(languageTag)) return "حزمة Gboard غير مدعومة";
                return "Unsupported Gboard package";
            case 0x7f03004e: // gboard_patches_developer_options_package_warning_message
                if ("ar".equals(languageTag)) return "حزمة لوحة المفاتيح الحالية هي %1$s. تدعم ترقيعات Qwerton الحزمة الرسمية com.google.android.inputmethod.latin وحزمة com.keyboard.qwerton فقط. قد يؤدي خلط الإصدارات من مصادر متعددة إلى عدم الاستقرار.";
                return "The current keyboard package is %1$s. Qwerton supports the official package com.google.android.inputmethod.latin and com.keyboard.qwerton. Mixing keyboard builds from multiple sources may cause instability.";
            case 0x7f030050: // gboard_patches_developer_options_try_anyway
                if ("ar".equals(languageTag)) return "المتابعة على أي حال";
                return "Try anyway";
            case 0x7f03004d: // gboard_patches_developer_options_launch_failed
                if ("ar".equals(languageTag)) return "تعذّر فتح خيارات المطور لـ %1$s.";
                return "Unable to open Developer options for %1$s.";
            case 0x7f030039: // gboard_patches_ai_writing_tools_title
                if ("ar".equals(languageTag)) return "أدوات الكتابة بالذكاء الاصطناعي";
                return "AI Writing Tools";
            case 0x7f030038: // gboard_patches_ai_writing_tools_summary
                if ("ar".equals(languageTag)) return "التحكم في توفر أدوات الكتابة بالذكاء الاصطناعي في Gboard، ودعم لوحات المفاتيح، وتوجيه المعالجة الخلفية.";
                return "Controls Gboard AI Writing Tools availability, keyboard support, and backend routing.";
            case 0x7f030036: // gboard_patches_ai_writing_tools_header_summary
                return "";
            case 0x7f030035: // gboard_patches_ai_writing_tools_error_title
                if ("ar".equals(languageTag)) return "أدوات الكتابة بالذكاء الاصطناعي غير متوفرة";
                return "AI Writing Tools unavailable";
            case 0x7f030034: // gboard_patches_ai_writing_tools_error_summary
                if ("ar".equals(languageTag)) return "تعذّر تحميل شاشة إعدادات أدوات الكتابة بالذكاء الاصطناعي. أعد فتح إعدادات لوحة المفاتيح وحاول مجدداً.";
                return "The AI Writing Tools settings screen failed to load. Reopen Keyboard settings and try again.";
            case 0x7f030033: // gboard_patches_ai_writing_tools_enabled_title
                if ("es".equals(languageTag)) return "Habilitar herramientas de escritura con IA";
                if ("fr".equals(languageTag)) return "Activer les outils d\\'écriture IA";
                if ("de".equals(languageTag)) return "KI-Schreibwerkzeuge aktivieren";
                if ("it".equals(languageTag)) return "Attiva strumenti di scrittura IA";
                if ("pt".equals(languageTag)) return "Ativar ferramentas de escrita com IA";
                if ("ru".equals(languageTag)) return "Включить инструменты письма с ИИ";
                if ("hi".equals(languageTag)) return "AI राइटिंग टूल्स सक्षम करें";
                if ("ja".equals(languageTag)) return "AI作成ツールを有効にする";
                if ("ko".equals(languageTag)) return "AI 글쓰기 도구 사용";
                if ("zh".equals(languageTag)) return "启用 AI 写作工具";
                if ("ar".equals(languageTag)) return "تفعيل أدوات الكتابة بالذكاء الاصطناعي";
                if ("in".equals(languageTag)) return "Aktifkan Alat Penulisan AI";
                if ("tr".equals(languageTag)) return "Yapay Zeka Yazma Araçlarını Etkinleştir";
                if ("vi".equals(languageTag)) return "Bật công cụ viết bằng AI";
                if ("pl".equals(languageTag)) return "Włącz narzędzia pisania AI";
                if ("nl".equals(languageTag)) return "AI-schrijftools inschakelen";
                if ("th".equals(languageTag)) return "เปิดใช้เครื่องมือเขียนด้วย AI";
                if ("uk".equals(languageTag)) return "Увімкнути інструменти письма зі ШІ";
                return "Enable AI Writing Tools";
            case 0x7f030032: // gboard_patches_ai_writing_tools_enabled_summary
                if ("es".equals(languageTag)) return "Muestra herramientas de escritura con IA en la tira de sugerencias para corrección instantánea, reescritura y sugerencias inteligentes.";
                if ("fr".equals(languageTag)) return "Affichez les outils d\\'écriture IA dans la bande de suggestions pour la relecture instantanée, la réécriture et les suggestions intelligentes.";
                if ("de".equals(languageTag)) return "KI-Schreibwerkzeuge in der Vorschlagsleiste für sofortiges Korrekturlesen, Umschreiben und intelligente Vorschläge anzeigen.";
                if ("it".equals(languageTag)) return "Mostra gli strumenti di scrittura IA nella barra dei suggerimenti per correzione immediata, riscrittura e suggerimenti smart.";
                if ("pt".equals(languageTag)) return "Mostra ferramentas de escrita com IA na barra de sugestões para revisão instantânea, reescrita de texto e sugestões inteligentes.";
                if ("ru".equals(languageTag)) return "Отображать инструменты письма с ИИ в строке подсказок для быстрой проверки, перефразирования и умных предложений.";
                if ("hi".equals(languageTag)) return "सुझाव पट्टी में त्वरित प्रूफरीडिंग, टेक्स्ट पुनर्लेखन और स्मार्ट सुझावों के लिए AI राइटिंग टूल्स दिखाएं।";
                if ("ja".equals(languageTag)) return "候補ストリップにAI作成ツールを表示し、即時の校正、文章の書き直し、スマートな提案を行います。";
                if ("ko".equals(languageTag)) return "실시간 교정, 텍스트 재작성 및 스마트 추천을 위해 추천 표시줄에 AI 글쓰기 도구를 표시합니다.";
                if ("zh".equals(languageTag)) return "在建议栏中显示 AI 写作工具，提供即时校对、文本重写和智能建议。";
                if ("ar".equals(languageTag)) return "إظهار أدوات الكتابة بالذكاء الاصطناعي في شريط الاقتراحات للتدقيق اللغوي الفوري وإعادة الصياغة والاقتراحات الذكية.";
                if ("in".equals(languageTag)) return "Tampilkan alat penulisan AI di strip saran untuk koreksi instan, penulisan ulang teks, dan saran cerdas.";
                if ("tr".equals(languageTag)) return "Anında düzeltme, metin yeniden yazma ve akıllı öneriler için öneri şeridinde Yapay Zeka yazma araçlarını gösterin.";
                if ("vi".equals(languageTag)) return "Hiển thị công cụ viết bằng AI trên dải gợi ý để sửa lỗi tức thì, viết lại văn bản và đề xuất thông minh.";
                if ("pl".equals(languageTag)) return "Pokaż narzędzia pisania AI na pasku sugestii do natychmiastowej korekty, redagowania tekstu i inteligentnych podpowiedzi.";
                if ("nl".equals(languageTag)) return "Toon AI-schrijftools in de suggestiebalk voor directe proeflezing, herschrijven van tekst en slimme suggesties.";
                if ("th".equals(languageTag)) return "แสดงเครื่องมือเขียนด้วย AI ในแถบคำแนะนำสำหรับการตรวจทาน แก้ไขข้อความ และคำแนะนำอัจฉริยะแบบทันที";
                if ("uk".equals(languageTag)) return "Показувати інструменти письма зі ШІ в рядку підказок для швидкого редагування, переписування тексту та розумних пропозицій.";
                return "Show AI writing tools in the suggestion strip for instant proofreading, text rewriting, and smart suggestions.";
            case 0x7f03002e: // gboard_patches_ai_writing_tools_all_keyboards_title
                if ("es".equals(languageTag)) return "Admitir todos los teclados";
                if ("fr".equals(languageTag)) return "Prendre en charge tous les claviers";
                if ("de".equals(languageTag)) return "Alle Tastaturen unterstützen";
                if ("it".equals(languageTag)) return "Supporta tutte le tastiere";
                if ("pt".equals(languageTag)) return "Suportar todos os teclados";
                if ("ru".equals(languageTag)) return "Поддержка всех клавиатур";
                if ("hi".equals(languageTag)) return "सभी कीबोर्ड का समर्थन करें";
                if ("ja".equals(languageTag)) return "すべてのキーボードをサポート";
                if ("ko".equals(languageTag)) return "모든 키보드 지원";
                if ("zh".equals(languageTag)) return "支持所有键盘";
                if ("ar".equals(languageTag)) return "دعم جميع لوحات المفاتيح";
                if ("in".equals(languageTag)) return "Dukung Semua Keyboard";
                if ("tr".equals(languageTag)) return "Tüm Klavyeleri Destekle";
                if ("vi".equals(languageTag)) return "Hỗ trợ tất cả bàn phím";
                if ("pl".equals(languageTag)) return "Obsługuj wszystkie klawiatury";
                if ("nl".equals(languageTag)) return "Alle toetsenborden ondersteunen";
                if ("th".equals(languageTag)) return "รองรับคีย์บอร์ดทั้งหมด";
                if ("uk".equals(languageTag)) return "Підтримка всіх клавіатур";
                return "Support All Keyboards";
            case 0x7f03002d: // gboard_patches_ai_writing_tools_all_keyboards_summary
                if ("es".equals(languageTag)) return "Habilita las herramientas de escritura con IA en todas las distribuciones de idioma y campos de entrada sin restricciones.";
                if ("fr".equals(languageTag)) return "Activez les outils d\\'écriture IA sur toutes les dispositions de langue et champs de saisie sans restriction.";
                if ("de".equals(languageTag)) return "KI-Schreibwerkzeuge für alle Sprachlayouts und Eingabefelder ohne Einschränkungen aktivieren.";
                if ("it".equals(languageTag)) return "Abilita gli strumenti di scrittura IA su tutti i layout di lingua e campi di testo senza restrizioni.";
                if ("pt".equals(languageTag)) return "Ative ferramentas de escrita com IA em todos os layouts de idiomas e campos de entrada sem restrições.";
                if ("ru".equals(languageTag)) return "Включить инструменты письма с ИИ во всех языковых раскладках и полях ввода без ограничений.";
                if ("hi".equals(languageTag)) return "बिना किसी प्रतिबंध के सभी भाषा लेआउट और इनपुट फ़ील्ड में AI राइटिंग टूल्स सक्षम करें।";
                if ("ja".equals(languageTag)) return "制限なしにすべての言語レイアウトと入力フィールドでAI作成ツールを有効にします。";
                if ("ko".equals(languageTag)) return "제한 없이 모든 언어 레이아웃 및 입력란에서 AI 글쓰기 도구를 사용합니다.";
                if ("zh".equals(languageTag)) return "无限制地在所有语言布局和输入字段中启用 AI 写作工具。";
                if ("ar".equals(languageTag)) return "تفعيل أدوات الكتابة بالذكاء الاصطناعي عبر جميع تخطيطات اللغات وحقول الإدخال بدون قيود.";
                if ("in".equals(languageTag)) return "Aktifkan Alat Penulisan AI di semua tata letak bahasa dan bidang masukan tanpa batasan.";
                if ("tr".equals(languageTag)) return "Tüm dil düzenlerinde ve giriş alanlarında kısıtlama olmaksızın Yapay Zeka Yazma Araçlarını etkinleştirin.";
                if ("vi".equals(languageTag)) return "Bật công cụ viết AI trên mọi bố cục ngôn ngữ và trường nhập mà không bị giới hạn.";
                if ("pl".equals(languageTag)) return "Włącz narzędzia pisania AI we wszystkich układach językowych i polach wprowadzania bez ograniczeń.";
                if ("nl".equals(languageTag)) return "Schakel AI-schrijftools in voor alle taallay-outs en invoervelden zonder beperkingen.";
                if ("th".equals(languageTag)) return "เปิดใช้เครื่องมือเขียนด้วย AI ในทุกรูปแบบแป้นพิมพ์ภาษาและช่องป้อนข้อมูลโดยไม่มีข้อจำกัด";
                if ("uk".equals(languageTag)) return "Увімкнути інструменти письма зі ШІ для всіх мовних розкладок і полів вводу без обмежень.";
                return "Enable AI Writing Tools across all language layouts and input fields without restrictions.";
            case 0x7f030031: // gboard_patches_ai_writing_tools_backend_type_title
                if ("ar".equals(languageTag)) return "محرك معالجة الذكاء الاصطناعي";
                return "AI Processing Backend";
            case 0x7f030030: // gboard_patches_ai_writing_tools_backend_type_summary
                if ("ar".equals(languageTag)) return "الاختيار بين المعالجة عبر سحابة Google أو الاستنتاج الخاص على الجهاز (AICore / Astrea).";
                return "Choose between Google Cloud processing or private on-device inference (AICore / Astrea).";
            case 0x7f03002f: // gboard_patches_ai_writing_tools_backend_type_dialog_title
                if ("ar".equals(languageTag)) return "محرك معالجة الذكاء الاصطناعي";
                return "AI Processing Backend";
            case 0x7f03003c: // gboard_patches_ai_writing_tools_v2_title
                if ("ar".equals(languageTag)) return "أدوات الكتابة (الإصدار 2)";
                return "Writing Tools V2";
            case 0x7f03003b: // gboard_patches_ai_writing_tools_v2_summary
                if ("ar".equals(languageTag)) return "تفعيل شرائح نمط \\'المقترحة\\' وشريط التعليمات الحرة \\'صف تعديلك\\'.";
                return "Enable \\'Suggested\\' style chips and \\'Describe your edit\\' freeform instruction bar.";
            case 0x7f03003a: // gboard_patches_ai_writing_tools_v2_badge
                if ("ar".equals(languageTag)) return "تجريبي";
                return "BETA";
            case 0x7f030037: // gboard_patches_ai_writing_tools_section_behavior
                if ("ar".equals(languageTag)) return "السلوك";
                return "Behavior";
            case 0x7f03002c: // gboard_patches_advanced_voice_title
                if ("ar".equals(languageTag)) return "الكتابة الصوتية المتقدمة";
                return "Advanced Voice Typing";
            case 0x7f030029: // gboard_patches_advanced_voice_summary
                if ("ar".equals(languageTag)) return "التحكم في فرض تفعيل الكتابة الصوتية المتقدمة.";
                return "Controls whether Advanced Voice Typing is forced on.";
            case 0x7f030010: // gboard_patches_advanced_voice_header_summary
                if ("ar".equals(languageTag)) return "الكتابة بالصوت -> الميزات المتقدمة، إضافة علامات الترقيم";
                return "Voice typing -> Advanced features, Add punctuation";
            case 0x7f03000d: // gboard_patches_advanced_voice_error_title
                if ("ar".equals(languageTag)) return "الكتابة الصوتية المتقدمة غير متوفرة";
                return "Advanced Voice Typing unavailable";
            case 0x7f03000c: // gboard_patches_advanced_voice_error_summary
                if ("ar".equals(languageTag)) return "تعذّر تحميل شاشة إعدادات الكتابة الصوتية المتقدمة. أعد فتح إعدادات لوحة المفاتيح وحاول مجدداً.";
                return "The Advanced Voice Typing settings screen failed to load. Reopen Keyboard settings and try again.";
            case 0x7f03000b: // gboard_patches_advanced_voice_enabled_title
                if ("es".equals(languageTag)) return "Habilitar escritura por voz avanzada";
                if ("fr".equals(languageTag)) return "Activer la saisie vocale avancée";
                if ("de".equals(languageTag)) return "Erweiterte Spracheingabe aktivieren";
                if ("it".equals(languageTag)) return "Attiva digitazione vocale avanzata";
                if ("pt".equals(languageTag)) return "Ativar digitação por voz avançada";
                if ("ru".equals(languageTag)) return "Включить расширенный голосовой ввод";
                if ("hi".equals(languageTag)) return "उन्नत वॉइस टाइपिंग सक्षम करें";
                if ("ja".equals(languageTag)) return "高度な音声入力を有効にする";
                if ("ko".equals(languageTag)) return "고급 음성 입력 사용";
                if ("zh".equals(languageTag)) return "启用高级语音输入";
                if ("ar".equals(languageTag)) return "تفعيل الكتابة بالصوت المتقدمة";
                if ("in".equals(languageTag)) return "Aktifkan Pengetikan Suara Lanjutan";
                if ("tr".equals(languageTag)) return "Gelişmiş Sesle Yazmayı Etkinleştir";
                if ("vi".equals(languageTag)) return "Bật nhập liệu bằng giọng nói nâng cao";
                if ("pl".equals(languageTag)) return "Włącz zaawansowane pisanie głosowe";
                if ("nl".equals(languageTag)) return "Geavanceerd spraakgestuurd typen inschakelen";
                if ("th".equals(languageTag)) return "เปิดใช้การพิมพ์ด้วยเสียงขั้นสูง";
                if ("uk".equals(languageTag)) return "Увімкнути розширене голосове введення";
                return "Enable Advanced Voice Typing";
            case 0x7f03000a: // gboard_patches_advanced_voice_enabled_summary
                if ("es".equals(languageTag)) return "Activa el dictado por voz Pixel Rambler para transcripción rápida en el dispositivo con puntuación automática.";
                if ("fr".equals(languageTag)) return "Activez la dictée vocale Pixel Rambler pour une synthèse vocale rapide sur l\\'appareil avec ponctuation automatique.";
                if ("de".equals(languageTag)) return "Pixel Rambler Sprachdiktat für schnelle Spracherkennung auf dem Gerät mit automatischer Zeichensetzung aktivieren.";
                if ("it".equals(languageTag)) return "Attiva la dettatura vocale Pixel Rambler per sintesi vocale rapida sul dispositivo con punteggiatura automatica.";
                if ("pt".equals(languageTag)) return "Ative o ditado por voz Pixel Rambler para conversão rápida de voz em texto no dispositivo com pontuação automática.";
                if ("ru".equals(languageTag)) return "Активируйте голосовой ввод Pixel Rambler для быстрого локального распознавания речи с автоматической пунктуацией.";
                if ("hi".equals(languageTag)) return "स्वचालित विराम चिह्नों के साथ तेज़ ऑन-डिवाइस स्पीच-टू-टेक्स्ट के लिए पिक्सेल रैम्बलर वॉयस डिक्टेशन सक्रिय करें।";
                if ("ja".equals(languageTag)) return "自動句読点機能を備えた高速なオンデバイス音声入力を可能にするPixel Rambler音声ディクテーションを有効にします。";
                if ("ko".equals(languageTag)) return "자동 구두점이 포함된 빠른 온디바이스 음성 텍스트 변환을 위해 Pixel Rambler 음성 입력을 활성화합니다.";
                if ("zh".equals(languageTag)) return "激活 Pixel Rambler 语音听写功能，实现快速且带自动标点的设备端语音转文字。";
                if ("ar".equals(languageTag)) return "تفعيل الإملاء الصوتي Pixel Rambler لتحويل الكلام إلى نص سريعاً على الجهاز مع علامات ترقيم تلقائية.";
                if ("in".equals(languageTag)) return "Aktifkan dikte suara Pixel Rambler untuk ucapan-ke-teks di perangkat yang cepat dengan tanda baca otomatis.";
                if ("tr".equals(languageTag)) return "Otomatik noktalama işaretleriyle hızlı cihaz içi konuşmayı metne dönüştürme için Pixel Rambler sesli diktesini etkinleştirin.";
                if ("vi".equals(languageTag)) return "Kích hoạt nhập liệu bằng giọng nói Pixel Rambler để chuyển giọng nói thành văn bản nhanh trên thiết bị với dấu câu tự động.";
                if ("pl".equals(languageTag)) return "Aktywuj dyktowanie głosowe Pixel Rambler, aby szybko przetwarzać mowę na tekst na urządzeniu z automatyczną interpunkcją.";
                if ("nl".equals(languageTag)) return "Activeer Pixel Rambler-spraakdictaat voor snelle spraak-naar-tekst op het apparaat met automatische interpunctie.";
                if ("th".equals(languageTag)) return "เปิดใช้การป้อนตามคำบอกด้วยเสียง Pixel Rambler เพื่อการแปลงเสียงพูดเป็นข้อความบนอุปกรณ์ที่รวดเร็วพร้อมเครื่องหมายวรรคตอนอัตโนมัติ";
                if ("uk".equals(languageTag)) return "Активуйте голосове диктування Pixel Rambler для швидкого розпізнавання мови на пристрої з автоматичною пунктуацією.";
                return "Activate Pixel Rambler voice dictation for fast on-device speech-to-text with automatic punctuation.";
            case 0x7f030020: // gboard_patches_advanced_voice_section_behavior
                if ("ar".equals(languageTag)) return "السلوك";
                return "Behavior";
            case 0x7f030021: // gboard_patches_advanced_voice_section_information
                if ("ar".equals(languageTag)) return "معلومات";
                return "Information";
            case 0x7f030022: // gboard_patches_advanced_voice_section_offline_speech_model
                if ("ar".equals(languageTag)) return "نموذج التعرف الصوتي بلا اتصال";
                return "Offline speech model";
            case 0x7f030023: // gboard_patches_advanced_voice_section_supported_languages
                if ("ar".equals(languageTag)) return "اللغات المدعومة";
                return "Supported languages";
            case 0x7f03002b: // gboard_patches_advanced_voice_supported_languages_title
                if ("ar".equals(languageTag)) return "اللغات المدعومة";
                return "Supported languages";
            case 0x7f03002a: // gboard_patches_advanced_voice_supported_languages_summary
                if ("ar".equals(languageTag)) return "تدعم en-US فقط مجموعة الميزات الكاملة.\\n\\nالإنجليزية: en-AU، en-CA، en-GB، en-IE، en-IN، en-SG، en-US\\nالألمانية: de-AT، de-BE، de-CH، de-DE\\nالفرنسية: fr-BE، fr-CA، fr-CH، fr-FR\\nالإيطالية: it-CH، it-IT\\nاليابانية: ja-JP\\nالإسبانية: es-ES، es-US";
                return "Only en-US supports the complete feature set.\\n\\nEnglish en-AU, en-CA, en-GB, en-IE, en-IN, en-SG, en-US\\nGerman de-AT, de-BE, de-CH, de-DE\\nFrench fr-BE, fr-CA, fr-CH, fr-FR\\nItalian it-CH, it-IT\\nJapanese ja-JP\\nSpanish es-ES, es-US";
            case 0x7f03000f: // gboard_patches_advanced_voice_github_star_title
                if ("ar".equals(languageTag)) return "ادعم هذا المشروع على GitHub 😊";
                return "Support this project on GitHub 😊";
            case 0x7f03000e: // gboard_patches_advanced_voice_github_star_summary
                if ("ar".equals(languageTag)) return "استغرق بناء هذه الميزة وقتاً وجهداً كبيرين. إذا نالت إعجابك وأفادتك، يُرجى دعم المشروع بنجمة على GitHub.";
                return "This feature took a significant amount of time to build. If it helps you, please give the project a Star on GitHub.";
            case 0x7f030026: // gboard_patches_advanced_voice_speech_services_present_title
                if ("ar".equals(languageTag)) return "خدمات التعرف على الكلام وتحويل النص إلى كلام (مثبّتة)";
                return "Speech Recognition & Synthesis (Installed)";
            case 0x7f030024: // gboard_patches_advanced_voice_speech_services_absent_title
                if ("ar".equals(languageTag)) return "خدمات التعرف على الكلام وتحويل النص إلى كلام (غير مثبّتة)";
                return "Speech Recognition & Synthesis (Not installed)";
            case 0x7f030028: // gboard_patches_advanced_voice_speech_services_unknown_title
                if ("ar".equals(languageTag)) return "خدمات التعرف على الكلام وتحويل النص إلى كلام (تعذّر التحقق)";
                return "Speech Recognition & Synthesis (Unable to verify)";
            case 0x7f030027: // gboard_patches_advanced_voice_speech_services_status_summary
                if ("ar".equals(languageTag)) return "الحزمة: com.google.android.tts. متطلب للكتابة الصوتية المتقدمة: تثبيت خدمات \\'التعرف على الكلام وتحويل النص إلى كلام\\' وتنزيل نموذج التعرف الصوتي بلا اتصال لكل لغة تستخدمها. انقر لفتح صفحته على Google Play.";
                return "Package: com.google.android.tts. Required for Advanced Voice Typing: install Speech Recognition & Synthesis and download the offline speech recognition model for every language you use. Tap to open its Google Play page.";
            case 0x7f030025: // gboard_patches_advanced_voice_speech_services_open_failed
                if ("ar".equals(languageTag)) return "تعذّر فتح صفحة خدمات \\'التعرف على الكلام وتحويل النص إلى كلام\\' على Google Play.";
                return "Unable to open the Speech Recognition & Synthesis Google Play page.";
            case 0x7f030007: // gboard_patches_advanced_voice_downloaded_languages_title
                if ("ar".equals(languageTag)) return "اللغات المنزّلة بلا اتصال";
                return "Downloaded offline languages";
            case 0x7f030005: // gboard_patches_advanced_voice_downloaded_languages_loading_summary
                if ("ar".equals(languageTag)) return "جارٍ التحقق من اللغات المنزّلة بلا اتصال…";
                return "Checking downloaded offline languages…";
            case 0x7f030003: // gboard_patches_advanced_voice_downloaded_languages_empty_summary
                if ("ar".equals(languageTag)) return "لم يتم العثور على أي لغات منزّلة بلا اتصال.";
                return "No downloaded offline languages detected.";
            case 0x7f030009: // gboard_patches_advanced_voice_downloaded_languages_unsupported_summary
                if ("ar".equals(languageTag)) return "لا يمكن لإصدار Android هذا الاستعلام عن اللغات المنزّلة بلا اتصال.";
                return "This Android version cannot query downloaded offline languages.";
            case 0x7f030008: // gboard_patches_advanced_voice_downloaded_languages_unavailable_summary
                if ("ar".equals(languageTag)) return "لا تتوفر خدمة تعرف صوتي على الجهاز.";
                return "No on-device speech recognition service is available.";
            case 0x7f030004: // gboard_patches_advanced_voice_downloaded_languages_error_summary
                if ("ar".equals(languageTag)) return "تعذّرت قراءة اللغات المنزّلة بلا اتصال. تحقق منها في تطبيق الكتابة المباشرة (Live Transcribe).";
                return "Unable to read downloaded offline languages. Check them in Live Transcribe.";
            case 0x7f030006: // gboard_patches_advanced_voice_downloaded_languages_separator
                if ("ar".equals(languageTag)) return "، ";
                return ", ";
            case 0x7f030012: // gboard_patches_advanced_voice_live_transcribe_manage_title
                if ("ar".equals(languageTag)) return "إدارة اللغات عبر تطبيق الكتابة المباشرة";
                return "Manage languages with Live Transcribe";
            case 0x7f030011: // gboard_patches_advanced_voice_live_transcribe_manage_summary
                if ("ar".equals(languageTag)) return "استخدم تطبيق الكتابة المباشرة (Live Transcribe) الرسمي من Google لتنزيل نماذج التعرف الصوتي بلا اتصال المطلوبة للكتابة الصوتية المتقدمة. في التطبيق، افتح الإعدادات ← المزيد من الإعدادات ← اللغة الأساسية.\\nانقر لفتح التطبيق.";
                return "Use Google’s official Live Transcribe app to download the Speech Recognition & Synthesis offline recognition models required for Advanced Voice Typing. In Live Transcribe, open Settings → More settings → Primary language.\\nTap to open Live Transcribe.";
            case 0x7f030013: // gboard_patches_advanced_voice_live_transcribe_open_failed
                if ("ar".equals(languageTag)) return "تعذّر فتح تطبيق الكتابة المباشرة أو صفحته على Google Play.";
                return "Unable to open Live Transcribe or its Google Play page.";
            case 0x7f03001b: // gboard_patches_advanced_voice_payload_present_title
                if ("ar".equals(languageTag)) return "حزمة الإملاء الصوتي (مثبّتة)";
                return "Dictation payload (Installed)";
            case 0x7f03001a: // gboard_patches_advanced_voice_payload_present_summary
                if ("ar".equals(languageTag)) return "تفي حزمة %1$s المثبتة حالياً بمتطلبات حزمة APK للكتابة الصوتية المتقدمة.";
                return "The currently installed %1$s meets the APK payload requirement for Advanced Voice Typing.";
            case 0x7f030019: // gboard_patches_advanced_voice_payload_present_requirement_title
                if ("ar".equals(languageTag)) return "متطلبات التثبيت (مستوفاة حالياً)";
                return "Installation requirement (currently met)";
            case 0x7f030018: // gboard_patches_advanced_voice_payload_present_requirement_summary
                if ("ar".equals(languageTag)) return "لا يلزم أي تنزيل حالياً. بالنسبة للتحديثات المستقبلية أو إعادة التثبيت، يجب عليك استخدام حزمة مجمّعة (Bundle) أو حزم مجزأة (APKM) وتطبيق الترقيع عبر Keyboard Patcher؛ فحزم APK المستقلة لن تعمل.\\nانقر لعرض صفحة التنزيل على APKMirror";
                return "No download is needed right now. For future updates or reinstalls, you must still use a bundle or split APKM and apply the patch with Keyboard Patcher; a standalone APK cannot work.\\nTap to view the APKMirror download page";
            case 0x7f030017: // gboard_patches_advanced_voice_payload_absent_title
                if ("ar".equals(languageTag)) return "حزمة الإملاء الصوتي (غير مثبّتة)";
                return "Dictation payload (Not installed)";
            case 0x7f030016: // gboard_patches_advanced_voice_payload_absent_summary
                if ("ar".equals(languageTag)) return "لا تحتوي حزمة %1$s المثبتة حالياً على مكتبة libdictation_jni.so المطلوبة للكتابة الصوتية المتقدمة.";
                return "The currently installed %1$s does not contain libdictation_jni.so, which Advanced Voice Typing requires.";
            case 0x7f030015: // gboard_patches_advanced_voice_payload_absent_requirement_title
                if ("ar".equals(languageTag)) return "الحصول على حزمة مجمّعة أو مجزأة (APKM)";
                return "Get a bundle or split APKM";
            case 0x7f030014: // gboard_patches_advanced_voice_payload_absent_requirement_summary
                if ("ar".equals(languageTag)) return "احصل على حزمة مجمّعة أو مجزأة (APKM) وطبّق الترقيع عبر Keyboard Patcher؛ فحزم APK المستقلة لن تعمل.\\nانقر لفتح صفحة التنزيل على APKMirror";
                return "Get a bundle or split APKM and apply the patch with Keyboard Patcher; a standalone APK cannot work.\\nTap to open the APKMirror download page";
            case 0x7f03001f: // gboard_patches_advanced_voice_payload_unknown_title
                if ("ar".equals(languageTag)) return "حزمة الإملاء الصوتي (تعذّر التحقق)";
                return "Dictation payload (Unable to verify)";
            case 0x7f03001e: // gboard_patches_advanced_voice_payload_unknown_summary
                if ("ar".equals(languageTag)) return "تعذّر فحص ملفات APK المثبتة لحزمة Gboard المحددة.";
                return "The installed APK files for the selected Gboard package could not be inspected.";
            case 0x7f03001d: // gboard_patches_advanced_voice_payload_unknown_requirement_title
                if ("ar".equals(languageTag)) return "التحقق من مصدر التثبيت";
                return "Verify the installation source";
            case 0x7f03001c: // gboard_patches_advanced_voice_payload_unknown_requirement_summary
                if ("ar".equals(languageTag)) return "من غير الواضح حالياً ما إذا كان يلزم تنزيل آخر. تأكد من أنك استخدمت حزمة مجمّعة أو مجزأة (APKM) وطبّقت الترقيع عبر Keyboard Patcher؛ فحزم APK المستقلة لن تعمل.\\nانقر لعرض صفحة التنزيل على APKMirror";
                return "It is currently unclear whether another download is needed. Verify that you used a bundle or split APKM and applied the patch with Keyboard Patcher; a standalone APK cannot work.\\nTap to view the APKMirror download page";
            case 0x7f030077: // gboard_patches_rounded_keys_enabled_title
                if ("es".equals(languageTag)) return "Teclas redondeadas";
                if ("fr".equals(languageTag)) return "Touches arrondies";
                if ("de".equals(languageTag)) return "Abgerundete Tasten";
                if ("it".equals(languageTag)) return "Tasti arrotondati";
                if ("pt".equals(languageTag)) return "Teclas arredondadas";
                if ("ru".equals(languageTag)) return "Скруглённые клавиши";
                if ("hi".equals(languageTag)) return "राउंडेड कीज़ (Rounded Keys)";
                if ("ja".equals(languageTag)) return "角丸キー";
                if ("ko".equals(languageTag)) return "둥근 키";
                if ("zh".equals(languageTag)) return "圆角按键";
                if ("ar".equals(languageTag)) return "مفاتيح مستديرة";
                if ("in".equals(languageTag)) return "Tombol Membulat";
                if ("tr".equals(languageTag)) return "Yuvarlatılmış Tuşlar";
                if ("vi".equals(languageTag)) return "Phím bo tròn";
                if ("pl".equals(languageTag)) return "Zaokrąglone klawisze";
                if ("nl".equals(languageTag)) return "Afgeronde toetsen";
                if ("th".equals(languageTag)) return "ปุ่มโค้งมน";
                if ("uk".equals(languageTag)) return "Закруглені клавіші";
                return "Rounded Keys";
            case 0x7f030076: // gboard_patches_rounded_keys_enabled_summary
                if ("es".equals(languageTag)) return "Habilita el estilo de teclas redondeadas Material 3 Expressive (Belka).";
                if ("fr".equals(languageTag)) return "Activer le style de touches arrondies Material 3 Expressive (Belka).";
                if ("de".equals(languageTag)) return "Material 3 Expressive abgerundeten Tastenstil (Belka) aktivieren.";
                if ("it".equals(languageTag)) return "Abilita lo stile dei tasti arrotondati Material 3 Expressive (Belka).";
                if ("pt".equals(languageTag)) return "Ative o estilo de teclas arredondadas Material 3 Expressive (Belka).";
                if ("ru".equals(languageTag)) return "Включить стиль скруглённых клавиш Material 3 Expressive (Belka).";
                if ("hi".equals(languageTag)) return "मटीरियल 3 एक्सप्रेसिव राउंडेड (Belka) कुंजी शैली सक्षम करें।";
                if ("ja".equals(languageTag)) return "Material 3 Expressiveの角丸（Belka）キースタイルを有効にします。";
                if ("ko".equals(languageTag)) return "Material 3 Expressive 둥근(Belka) 키 스타일을 사용합니다.";
                if ("zh".equals(languageTag)) return "启用 Material 3 Expressive 圆角 (Belka) 按键样式。";
                if ("ar".equals(languageTag)) return "تفعيل نمط المفاتيح المستديرة Material 3 Expressive (Belka).";
                if ("in".equals(languageTag)) return "Aktifkan gaya tombol membulat Material 3 Expressive (Belka).";
                if ("tr".equals(languageTag)) return "Material 3 Expressive yuvarlatılmış (Belka) tuş stilini etkinleştirin.";
                if ("vi".equals(languageTag)) return "Bật kiểu phím bo tròn Material 3 Expressive (Belka).";
                if ("pl".equals(languageTag)) return "Włącz zaokrąglony styl klawiszy Material 3 Expressive (Belka).";
                if ("nl".equals(languageTag)) return "Schakel Material 3 Expressive afgeronde (Belka) toetsstijl in.";
                if ("th".equals(languageTag)) return "เปิดใช้รูปแบบปุ่มโค้งมน Material 3 Expressive (Belka)";
                if ("uk".equals(languageTag)) return "Увімкнути закруглений стиль клавіш Material 3 Expressive (Belka).";
                return "Enable Material 3 Expressive rounded (Belka) key style.";
            case 0x7f03005d: // gboard_patches_frequently_used_emojis_title
                if ("es".equals(languageTag)) return "Emojis de uso frecuente";
                if ("fr".equals(languageTag)) return "Émojis fréquemment utilisés";
                if ("de".equals(languageTag)) return "Häufig verwendete Emojis";
                if ("it".equals(languageTag)) return "Emoji usati di frequente";
                if ("pt".equals(languageTag)) return "Emojis usados com frequência";
                if ("ru".equals(languageTag)) return "Часто используемые эмодзи";
                if ("hi".equals(languageTag)) return "अक्सर उपयोग किए जाने वाले इमोजी";
                if ("ja".equals(languageTag)) return "よく使う絵文字";
                if ("ko".equals(languageTag)) return "자주 사용하는 그림문자";
                if ("zh".equals(languageTag)) return "常用表情符号";
                if ("ar".equals(languageTag)) return "الرموز التعبيرية الأكثر استخداماً";
                if ("in".equals(languageTag)) return "Emoji yang sering digunakan";
                if ("tr".equals(languageTag)) return "Sık kullanılan emojiler";
                if ("vi".equals(languageTag)) return "Biểu tượng cảm xúc thường dùng";
                if ("pl".equals(languageTag)) return "Często używane emotikony";
                if ("nl".equals(languageTag)) return "Veelgebruikte emoji\\'s";
                if ("th".equals(languageTag)) return "อีโมจิที่ใช้บ่อย";
                if ("uk".equals(languageTag)) return "Часто використовувані емодзі";
                return "Frequently used emojis";
            case 0x7f03005c: // gboard_patches_frequently_used_emojis_summary
                if ("es".equals(languageTag)) return "Mostrar emojis de uso frecuente en lugar de emojis recientes en el panel de emojis";
                if ("fr".equals(languageTag)) return "Afficher les émojis fréquemment utilisés au lieu des récents dans le tiroir d\\'émojis";
                if ("de".equals(languageTag)) return "Häufig verwendete Emojis anstelle von zuletzt verwendeten Emojis im Emoji-Bereich anzeigen";
                if ("it".equals(languageTag)) return "Mostra gli emoji usati di frequente anziché quelli recenti nel cassetto delle emoji";
                if ("pt".equals(languageTag)) return "Mostrar emojis usados com frequência em vez de emojis recentes na gaveta de emojis";
                if ("ru".equals(languageTag)) return "Показывать часто используемые эмодзи вместо недавних на панели эмодзи";
                if ("hi".equals(languageTag)) return "इमोजी ड्रॉअर में हाल ही में उपयोग किए गए इमोजी के बजाय अक्सर उपयोग किए जाने वाले इमोजी दिखाएं";
                if ("ja".equals(languageTag)) return "絵文字ドロワーで最近使用した絵文字の代わりによく使う絵文字を表示します";
                if ("ko".equals(languageTag)) return "그림문자 서랍에 최근 사용한 그림문자 대신 자주 사용하는 그림문자를 표시합니다";
                if ("zh".equals(languageTag)) return "在表情面板中显示常用表情而不是最近使用的表情";
                if ("ar".equals(languageTag)) return "إظهار الرموز التعبيرية الأكثر استخداماً بدلاً من المستخدمة حديثاً في درج الرموز التعبيرية";
                if ("in".equals(languageTag)) return "Tampilkan emoji yang sering digunakan alih-alih emoji terbaru di laci emoji";
                if ("tr".equals(languageTag)) return "Emoji çekmecesinde son kullanılan emojiler yerine sık kullanılan emojileri göster";
                if ("vi".equals(languageTag)) return "Hiển thị biểu tượng cảm xúc thường dùng thay vì biểu tượng gần đây trong ngăn biểu tượng";
                if ("pl".equals(languageTag)) return "Pokaż często używane emotikony zamiast ostatnio używanych w panelu emotikonów";
                if ("nl".equals(languageTag)) return "Toon veelgebruikte emoji\\'s in plaats van recent gebruikte emoji\\'s in het emojipaneel";
                if ("th".equals(languageTag)) return "แสดงอีโมจิที่ใช้บ่อยแทนอีโมจิที่ใช้ล่าสุดในลิ้นชักอีโมจิ";
                if ("uk".equals(languageTag)) return "Показувати часто використовувані емодзі замість нещодавніх на панелі емодзі";
                return "Show frequently used emojis instead of recently used emojis in the emoji drawer";
            case 0x7f03005f: // gboard_patches_google_sans_title
                if ("es".equals(languageTag)) return "Tipografía Google Sans Flex";
                if ("fr".equals(languageTag)) return "Typographie Google Sans Flex";
                if ("de".equals(languageTag)) return "Google Sans Flex Typografie";
                if ("it".equals(languageTag)) return "Tipografia Google Sans Flex";
                if ("pt".equals(languageTag)) return "Tipografia Google Sans Flex";
                if ("ru".equals(languageTag)) return "Шрифт Google Sans Flex";
                if ("hi".equals(languageTag)) return "Google Sans Flex टाइपोग्राफी";
                if ("ja".equals(languageTag)) return "Google Sans Flex タイポグラフィ";
                if ("ko".equals(languageTag)) return "Google Sans Flex 서체";
                if ("zh".equals(languageTag)) return "Google Sans Flex 字体";
                if ("ar".equals(languageTag)) return "خط Google Sans Flex";
                if ("in".equals(languageTag)) return "Tipografi Google Sans Flex";
                if ("tr".equals(languageTag)) return "Google Sans Flex tipografisi";
                if ("vi".equals(languageTag)) return "Phông chữ Google Sans Flex";
                if ("pl".equals(languageTag)) return "Typografia Google Sans Flex";
                if ("nl".equals(languageTag)) return "Google Sans Flex-typografie";
                if ("th".equals(languageTag)) return "ตัวพิมพ์ Google Sans Flex";
                if ("uk".equals(languageTag)) return "Шрифт Google Sans Flex";
                return "Google Sans Flex typography";
            case 0x7f03005e: // gboard_patches_google_sans_summary
                if ("es".equals(languageTag)) return "Habilita la fuente Google Sans Flex en las teclas del teclado y el estilo Material 3 Expressive.";
                if ("fr".equals(languageTag)) return "Activer la police Google Sans Flex sur les touches du clavier et le style Material 3 Expressive.";
                if ("de".equals(languageTag)) return "Google Sans Flex-Schriftart auf Tastenkappen und Material 3 Expressive-Stil aktivieren.";
                if ("it".equals(languageTag)) return "Abilita il carattere Google Sans Flex sui tasti della tastiera e lo stile Material 3 Expressive.";
                if ("pt".equals(languageTag)) return "Ative a fonte Google Sans Flex nas teclas do teclado e o estilo Material 3 Expressive.";
                if ("ru".equals(languageTag)) return "Включить шрифт Google Sans Flex на клавишах клавиатуры и стиль Material 3 Expressive.";
                if ("hi".equals(languageTag)) return "कीबोर्ड कीकैप्स पर Google Sans Flex फ़ॉन्ट और मटीरियल 3 एक्सप्रेसिव स्टाइल सक्षम करें।";
                if ("ja".equals(languageTag)) return "キーボードのキーキャップでGoogle Sans FlexフォントとMaterial 3 Expressiveスタイルを有効にします。";
                if ("ko".equals(languageTag)) return "키보드 키캡에 Google Sans Flex 글꼴 및 Material 3 Expressive 스타일을 적용합니다.";
                if ("zh".equals(languageTag)) return "在键盘键帽上启用 Google Sans Flex 字体和 Material 3 Expressive 样式。";
                if ("ar".equals(languageTag)) return "تفعيل خط Google Sans Flex على مفاتيح لوحة المفاتيح ونمط Material 3 Expressive.";
                if ("in".equals(languageTag)) return "Aktifkan font Google Sans Flex pada tombol keyboard dan gaya Material 3 Expressive.";
                if ("tr".equals(languageTag)) return "Klavye tuş başlıklarında Google Sans Flex yazı tipini ve Material 3 Expressive stilini etkinleştirin.";
                if ("vi".equals(languageTag)) return "Bật phông chữ Google Sans Flex trên các phím bàn phím và kiểu Material 3 Expressive.";
                if ("pl".equals(languageTag)) return "Włącz czcionkę Google Sans Flex na klawiszach klawiatury i styl Material 3 Expressive.";
                if ("nl".equals(languageTag)) return "Schakel het lettertype Google Sans Flex op toetsen en Material 3 Expressive-stijl in.";
                if ("th".equals(languageTag)) return "เปิดใช้ฟอนต์ Google Sans Flex บนแป้นคีย์บอร์ดและรูปแบบ Material 3 Expressive";
                if ("uk".equals(languageTag)) return "Увімкнути шрифт Google Sans Flex на клавішах клавіатури та стиль Material 3 Expressive.";
                return "Enable Google Sans Flex font on keyboard keycaps and Material 3 Expressive styling.";
            case 0x7f03007c: // gboard_patches_undo_button_title
                if ("es".equals(languageTag)) return "Botón de deshacer";
                if ("fr".equals(languageTag)) return "Bouton annuler";
                if ("de".equals(languageTag)) return "Schaltfläche „Rückgängig“";
                if ("it".equals(languageTag)) return "Pulsante Annulla";
                if ("pt".equals(languageTag)) return "Botão de desfazer";
                if ("ru".equals(languageTag)) return "Кнопка «Отменить»";
                if ("hi".equals(languageTag)) return "अनडू बटन (Undo button)";
                if ("ja".equals(languageTag)) return "元に戻すボタン";
                if ("ko".equals(languageTag)) return "실행 취소 버튼";
                if ("zh".equals(languageTag)) return "撤消按钮";
                if ("ar".equals(languageTag)) return "زر التراجع";
                if ("in".equals(languageTag)) return "Tombol Urungkan";
                if ("tr".equals(languageTag)) return "Geri al düğmesi";
                if ("vi".equals(languageTag)) return "Nút hoàn tác";
                if ("pl".equals(languageTag)) return "Przycisk cofania";
                if ("nl".equals(languageTag)) return "Knop Ongedaan maken";
                if ("th".equals(languageTag)) return "ปุ่มเลิกทำ";
                if ("uk".equals(languageTag)) return "Кнопка «Скасувати»";
                return "Undo button";
            case 0x7f03007b: // gboard_patches_undo_button_summary
                if ("es".equals(languageTag)) return "Mostrar el chip Deshacer en la barra de sugerencias después de autocorrecciones y ediciones.";
                if ("fr".equals(languageTag)) return "Afficher le bouton Annuler dans la barre de suggestions après autocorrection et modifications.";
                if ("de".equals(languageTag)) return "Proaktiven „Rückgängig“-Chip in der Vorschlagsleiste nach Autokorrektur und Textänderungen anzeigen.";
                if ("it".equals(languageTag)) return "Mostra il chip Annulla nella barra dei suggerimenti dopo la correzione automatica e le modifiche.";
                if ("pt".equals(languageTag)) return "Mostrar o chip Desfazer na barra de sugestões após autocorreção e edições de texto.";
                if ("ru".equals(languageTag)) return "Показывать значок отмены в строке подсказок после автоисправления и редактирования текста.";
                if ("hi".equals(languageTag)) return "स्वतः सुधार और टेक्स्ट संपादन के बाद सुझाव पट्टी में सक्रिय अनडू चिप दिखाएं।";
                if ("ja".equals(languageTag)) return "自動修正やテキスト編集の後、候補ストリップにプロアクティブな「元に戻す」チップを表示します。";
                if ("ko".equals(languageTag)) return "자동 수정 및 텍스트 편집 후 제안 스트립에 실행 취소 칩을 표시합니다.";
                if ("zh".equals(languageTag)) return "在自动更正和文本编辑后在候选词栏中显示主动撤消条目。";
                if ("ar".equals(languageTag)) return "إظهار شريحة التراجع الاستباقية في شريط الاقتراحات بعد التصحيح التلقائي وتعديلات النص.";
                if ("in".equals(languageTag)) return "Tampilkan chip Urungkan proaktif di strip saran setelah koreksi otomatis dan edit teks.";
                if ("tr".equals(languageTag)) return "Otomatik düzeltme ve metin düzenlemelerinden sonra öneri şeridinde geri alma çipi gösterin.";
                if ("vi".equals(languageTag)) return "Hiển thị chip Hoàn tác chủ động trong dải gợi ý sau khi tự động sửa và chỉnh sửa văn bản.";
                if ("pl".equals(languageTag)) return "Pokaż proaktywny kafelek Cofnij na pasku podpowiedzi po autokorekcie i edycji tekstu.";
                if ("nl".equals(languageTag)) return "Toon een proactieve Ongedaan maken-knop in de suggestiebalk na autocorrectie en bewerkingen.";
                if ("th".equals(languageTag)) return "แสดงชิปเลิกทำในแถบข้อเสนอแนะหลังจากแก้ไขคำผิดอัตโนมัติและแก้ไขข้อความ";
                if ("uk".equals(languageTag)) return "Показувати активний значок скасування на панелі підказок після автовиправлення та редагування.";
                return "Show proactive Undo chip in suggestion strip after autocorrection and text edits.";
            case 0x7f030090: // gboard_patches_language_cycle_skip_duplicates_title
                if ("es".equals(languageTag)) return "Omitir pares de idiomas duplicados";
                if ("fr".equals(languageTag)) return "Ignorer les paires de langues en double";
                if ("de".equals(languageTag)) return "Doppelte Sprachpaare überspringen";
                if ("it".equals(languageTag)) return "Salta le coppie di lingue duplicate";
                if ("pt".equals(languageTag)) return "Ignorar pares de idiomas duplicados";
                if ("ru".equals(languageTag)) return "Пропускать повторяющиеся языковые пары";
                if ("hi".equals(languageTag)) return "डुप्लिकेट भाषा जोड़े छोड़ें";
                if ("ja".equals(languageTag)) return "重複する言語ペアをスキップ";
                if ("ko".equals(languageTag)) return "중복된 언어 쌍 건너뛰기";
                if ("zh".equals(languageTag)) return "跳过重复的语言组合";
                if ("ar".equals(languageTag)) return "تخطي أزواج اللغات المكررة";
                if ("in".equals(languageTag)) return "Lewati pasangan bahasa duplikat";
                if ("tr".equals(languageTag)) return "Yinelenen dil çiftlerini atla";
                if ("vi".equals(languageTag)) return "Bỏ qua các cặp ngôn ngữ trùng lặp";
                if ("pl".equals(languageTag)) return "Pomijaj zduplikowane pary języków";
                if ("nl".equals(languageTag)) return "Dubbele taalparen overslaan";
                if ("th".equals(languageTag)) return "ข้ามคู่ภาษาที่ซ้ำกัน";
                if ("uk".equals(languageTag)) return "Пропускати повторювані мовні пари";
                return "Skip duplicate language pairs";
            case 0x7f030091: // gboard_patches_language_cycle_skip_duplicates_summary
                if ("es".equals(languageTag)) return "La tecla del globo omite combinaciones multilingües invertidas, p. ej., alemán + inglés si inglés + alemán aparece antes.";
                if ("fr".equals(languageTag)) return "La touche globe ignore les combinaisons multilingues inversées, p. ex. allemand + anglais si anglais + allemand apparaît avant.";
                if ("de".equals(languageTag)) return "Die Globustaste überspringt umgekehrte mehrsprachige Kombinationen, z. B. Deutsch + Englisch, wenn Englisch + Deutsch zuerst kommt.";
                if ("it".equals(languageTag)) return "Il tasto globo salta le combinazioni multilingue invertite, ad es. tedesco + inglese se inglese + tedesco viene prima.";
                if ("pt".equals(languageTag)) return "A tecla do globo ignora combinações multilíngues invertidas, por ex. alemão + inglês quando inglês + alemão vem primeiro.";
                if ("ru".equals(languageTag)) return "Клавиша с глобусом пропускает обратные многоязычные сочетания, например немецкий + английский, если английский + немецкий идёт раньше.";
                if ("hi".equals(languageTag)) return "ग्लोब कुंजी उलटे बहुभाषी संयोजनों को छोड़ देती है, जैसे जर्मन + अंग्रेज़ी, जब अंग्रेज़ी + जर्मन पहले आता है।";
                if ("ja".equals(languageTag)) return "地球儀キーで、逆順の多言語の組み合わせをスキップします（例: 英語 + ドイツ語が先にある場合のドイツ語 + 英語）。";
                if ("ko".equals(languageTag)) return "지구본 키가 순서만 바뀐 다국어 조합을 건너뜁니다. 예: 영어 + 독일어가 먼저 있을 때 독일어 + 영어.";
                if ("zh".equals(languageTag)) return "地球键会跳过顺序相反的多语言组合，例如英语 + 德语在前时跳过德语 + 英语。";
                if ("ar".equals(languageTag)) return "يتخطى مفتاح الكرة الأرضية التركيبات متعددة اللغات المعكوسة، مثل الألمانية + الإنجليزية عندما تأتي الإنجليزية + الألمانية أولاً.";
                if ("in".equals(languageTag)) return "Tombol globe melewati kombinasi multibahasa terbalik, mis. Jerman + Inggris jika Inggris + Jerman muncul lebih dulu.";
                if ("tr".equals(languageTag)) return "Dünya tuşu ters çevrilmiş çok dilli kombinasyonları atlar; ör. önce İngilizce + Almanca varsa Almanca + İngilizce.";
                if ("vi".equals(languageTag)) return "Phím quả địa cầu bỏ qua các tổ hợp đa ngôn ngữ đảo ngược, ví dụ Đức + Anh khi Anh + Đức đứng trước.";
                if ("pl".equals(languageTag)) return "Klawisz globusa pomija odwrócone kombinacje wielojęzyczne, np. niemiecki + angielski, gdy angielski + niemiecki jest wcześniej.";
                if ("nl".equals(languageTag)) return "De wereldbaltoets slaat omgekeerde meertalige combinaties over, bijv. Duits + Engels als Engels + Duits eerst komt.";
                if ("th".equals(languageTag)) return "ปุ่มลูกโลกจะข้ามชุดภาษาหลายภาษาที่สลับลำดับ เช่น เยอรมัน + อังกฤษ เมื่อมี อังกฤษ + เยอรมัน อยู่ก่อน";
                if ("uk".equals(languageTag)) return "Клавіша з глобусом пропускає обернені багатомовні поєднання, напр. німецька + англійська, якщо англійська + німецька йде раніше.";
                return "The globe key skips reversed multilingual combinations, e.g. German + English when English + German comes first.";
            case 0x7f030092: // gboard_patches_spacebar_label_title
                if ("es".equals(languageTag)) return "Mostrar etiqueta de barra espaciadora";
                if ("fr".equals(languageTag)) return "Afficher l\\'étiquette de la barre d\\'espace";
                if ("de".equals(languageTag)) return "Beschriftung der Leertaste anzeigen";
                if ("it".equals(languageTag)) return "Mostra etichetta barra spaziatrice";
                if ("pt".equals(languageTag)) return "Mostrar rótulo da barra de espaço";
                if ("ru".equals(languageTag)) return "Отображать надпись на пробеле";
                if ("hi".equals(languageTag)) return "स्पेस कुंजी का लेबल दिखाएं";
                if ("ja".equals(languageTag)) return "スペースキーのラベルを表示";
                if ("ko".equals(languageTag)) return "스페이스 키 라벨 표시";
                if ("zh".equals(languageTag)) return "显示空格键标签";
                if ("ar".equals(languageTag)) return "إظهار تسمية مفتاح المسافة";
                return "Show Space key label";
            case 0x7f030093: // gboard_patches_spacebar_label_summary
                if ("es".equals(languageTag)) return "Mostrar la etiqueta \\\"Espacio\\\" en la barra espaciadora (o en blanco)";
                if ("fr".equals(languageTag)) return "Afficher l\\'étiquette « Espace » sur la barre d\\'espace (sinon vide)";
                if ("de".equals(languageTag)) return "Beschriftung „Leertaste“ auf der Leertaste anzeigen (sonst leer)";
                if ("it".equals(languageTag)) return "Mostra l\\'etichetta \\\"Spazio\\\" sulla barra spaziatrice (altrimenti vuota)";
                if ("pt".equals(languageTag)) return "Exibir rótulo \\\"Espaço\\\" na barra de espaço (caso contrário em branco)";
                if ("ru".equals(languageTag)) return "Отображать надпись «Пробел» на клавише пробела (иначе пусто)";
                if ("hi".equals(languageTag)) return "स्पेसबार बटन पर \\\"Space\\\" लेबल दिखाएं (अन्यथा खाली)";
                if ("ja".equals(languageTag)) return "スペースバーに「Space」ラベルを表示します（オフの場合は空白）";
                if ("ko".equals(languageTag)) return "스페이스바에 \\\"Space\\\" 라벨을 표시합니다 (꺼지면 비어 있음)";
                if ("zh".equals(languageTag)) return "在空格键上显示“Space”标签（关闭时为空白）";
                if ("ar".equals(languageTag)) return "عرض تسمية \\\"مسافة\\\" على شريط المسافة (وإلا تكون فارغة)";
                return "Display \\\"Space\\\" label on the spacebar button (otherwise blank)";
            case 0x7f030094: // gboard_patches_spacebar_long_press_language_title
                if ("es".equals(languageTag)) return "Cambiar idioma al mantener presionada la barra espaciadora";
                if ("fr".equals(languageTag)) return "Changement de langue par appui long sur la barre d\\'espace";
                if ("de".equals(languageTag)) return "Sprachauswahl durch langes Drücken der Leertaste";
                if ("it".equals(languageTag)) return "Cambio lingua con pressione prolungata della barra spaziatrice";
                if ("pt".equals(languageTag)) return "Troca de idioma ao manter a barra de espaço pressionada";
                if ("ru".equals(languageTag)) return "Переключение языка долгим нажатием на пробел";
                if ("hi".equals(languageTag)) return "स्पेसबार को दबाए रखकर भाषा बदलें";
                if ("ja".equals(languageTag)) return "スペースバー長押しで言語切り替え";
                if ("ko".equals(languageTag)) return "스페이스바를 길게 눌러 언어 전환";
                if ("zh".equals(languageTag)) return "长按空格键切换语言";
                if ("ar".equals(languageTag)) return "التبديل بين اللغات بالضغط مع الاستمرار على مفتاح المسافة";
                return "Spacebar long-press language switcher";
            case 0x7f030095: // gboard_patches_spacebar_long_press_language_summary
                if ("es".equals(languageTag)) return "Mantenga presionada la barra espaciadora para cambiar o descargar idiomas";
                if ("fr".equals(languageTag)) return "Appuyez longuement sur la barre d\\'espace pour changer ou télécharger des langues";
                if ("de".equals(languageTag)) return "Leertaste gedrückt halten, um Sprachen zu wechseln oder herunterzuladen";
                if ("it".equals(languageTag)) return "Tieni premuta la barra spaziatrice per cambiare o scaricare lingue";
                if ("pt".equals(languageTag)) return "Pressione e segure a barra de espaço para alternar ou baixar idiomas";
                if ("ru".equals(languageTag)) return "Удерживайте пробел для переключения или загрузки языков";
                if ("hi".equals(languageTag)) return "भाषा बदलने या डाउनलोड करने के लिए स्पेसबार को दबाकर रखें";
                if ("ja".equals(languageTag)) return "スペースバーを長押しして言語の切り替えやダウンロードを行います";
                if ("ko".equals(languageTag)) return "스페이스바를 길게 눌러 언어를 전환하거나 다운로드합니다";
                if ("zh".equals(languageTag)) return "长按空格键可切换或下载语言";
                if ("ar".equals(languageTag)) return "اضغط مطولاً على مفتاح المسافة للتبديل بين اللغات أو تنزيلها";
                return "Press and hold the spacebar to switch or download languages";
            case 0x7f03004a: // gboard_patches_clipboard_history_title
                if ("ar".equals(languageTag)) return "سجل الحافظة";
                return "Clipboard history";
            case 0x7f030049: // gboard_patches_clipboard_history_summary
                if ("ar".equals(languageTag)) return "إدارة مدة الاحتفاظ بالحافظة";
                return "Manage clipboard retention duration";
            case 0x7f030047: // gboard_patches_clipboard_history_header_summary
                if ("ar".equals(languageTag)) return "تكوين مدة الاحتفاظ بعناصر الحافظة";
                return "Configure how long clipboard items are kept";
            case 0x7f030046: // gboard_patches_clipboard_history_error_title
                if ("ar".equals(languageTag)) return "إعدادات الحافظة غير متوفرة";
                return "Clipboard settings unavailable";
            case 0x7f030045: // gboard_patches_clipboard_history_error_summary
                if ("ar".equals(languageTag)) return "تعذر تحميل تفضيلات سجل الحافظة";
                return "Could not load clipboard history preferences";
            case 0x7f030044: // gboard_patches_clipboard_history_duration_title
                if ("ar".equals(languageTag)) return "مدة الاحتفاظ بالسجل";
                return "History retention";
            case 0x7f030043: // gboard_patches_clipboard_history_duration_summary
                if ("ar".equals(languageTag)) return "اختر مدة الاحتفاظ بالعناصر غير المثبتة";
                return "Choose how long unpinned items are kept";
            case 0x7f030041: // gboard_patches_clipboard_history_duration_dialog_title
                if ("ar".equals(languageTag)) return "مدة سجل الحافظة";
                return "Clipboard history duration";
            case 0x7f03003d: // gboard_patches_clipboard_history_duration_1h
                if ("ar".equals(languageTag)) return "ساعة واحدة";
                return "1 hour";
            case 0x7f03003e: // gboard_patches_clipboard_history_duration_24h
                if ("ar".equals(languageTag)) return "24 ساعة";
                return "24 hours";
            case 0x7f030040: // gboard_patches_clipboard_history_duration_7d
                if ("ar".equals(languageTag)) return "7 أيام";
                return "7 days";
            case 0x7f03003f: // gboard_patches_clipboard_history_duration_30d
                if ("ar".equals(languageTag)) return "30 يوماً";
                return "30 days";
            case 0x7f030042: // gboard_patches_clipboard_history_duration_never
                if ("ar".equals(languageTag)) return "أبداً (غير محدود / الحذف اليدوي فقط)";
                return "Never (Unlimited / Manual deletion only)";
            case 0x7f030048: // gboard_patches_clipboard_history_section_behavior
                if ("ar".equals(languageTag)) return "سلوك الاحتفاظ";
                return "Retention behavior";
            case 0x7f030098: // gboard_patches_update_title
                if ("ar".equals(languageTag)) return "تحديثات لوحة المفاتيح";
                return "Keyboard updates";
            case 0x7f030097: // gboard_patches_update_summary
                if ("ar".equals(languageTag)) return "التحقق من وجود تحديثات وعرض سجل التغييرات وتنزيل APK";
                return "Check for updates, view changelog & download APK";
            case 0x7f030084: // gboard_patches_update_header_title
                if ("ar".equals(languageTag)) return "التحديثات";
                return "Updates";
            case 0x7f030083: // gboard_patches_update_header_summary
                if ("ar".equals(languageTag)) return "تحديثات مباشرة وسجلات التغيير وتنزيل APK من GitHub";
                return "Direct updates, changelogs & APK downloads from GitHub";
            case 0x7f03008d: // gboard_patches_update_status_checking_title
                if ("ar".equals(languageTag)) return "جارٍ التحقق من وجود تحديثات...";
                return "Checking for updates...";
            case 0x7f03008c: // gboard_patches_update_status_checking_summary
                if ("ar".equals(languageTag)) return "جارٍ الاتصال بمستودع إصدارات GitHub...";
                return "Connecting to GitHub Releases repository...";
            case 0x7f03008b: // gboard_patches_update_status_available_title
                if ("ar".equals(languageTag)) return "التحديث متوفر";
                return "Update available";
            case 0x7f03008a: // gboard_patches_update_status_available_summary
                if ("ar".equals(languageTag)) return "يتوفر إصدار جديد من Qwerton للتنزيل.";
                return "A new version of Qwerton is available for download.";
            case 0x7f03008f: // gboard_patches_update_status_downloaded_title
                if ("ar".equals(languageTag)) return "اكتمل التنزيل";
                return "Download completed";
            case 0x7f03008e: // gboard_patches_update_status_downloaded_summary
                if ("ar".equals(languageTag)) return "تم تنزيل ملف APK للتحديث. اضغط على تثبيت أدناه.";
                return "Update APK has been downloaded. Tap Install below.";
            case 0x7f030096: // gboard_patches_update_status_uptodate_title
                if ("ar".equals(languageTag)) return "أنت على آخر تحديث";
                return "You\\'re up to date";
            case 0x7f03007e: // gboard_patches_update_action_download
                if ("ar".equals(languageTag)) return "تنزيل وتثبيت APK";
                return "Download & Install APK";
            case 0x7f030081: // gboard_patches_update_action_view_github
                if ("ar".equals(languageTag)) return "عرض على GitHub";
                return "View on GitHub";
            case 0x7f030082: // gboard_patches_update_action_view_github_summary
                if ("ar".equals(languageTag)) return "افتح صفحة الإصدار في متصفحك";
                return "Open the release page in your browser";
            case 0x7f03007d: // gboard_patches_update_action_check_now
                if ("ar".equals(languageTag)) return "التحقق من وجود تحديثات";
                return "Check for updates";
            case 0x7f03007f: // gboard_patches_update_action_view_all_releases
                if ("ar".equals(languageTag)) return "عرض جميع الإصدارات على GitHub";
                return "View all releases on GitHub";
            case 0x7f030080: // gboard_patches_update_action_view_all_releases_summary
                if ("ar".equals(languageTag)) return "افتح صفحة الإصدارات في متصفحك";
                return "Open the releases page in your browser";
            case 0x7f030087: // gboard_patches_update_section_actions
                if ("ar".equals(languageTag)) return "الإجراءات";
                return "Actions";
            case 0x7f030086: // gboard_patches_update_pref_autocheck_title
                if ("ar".equals(languageTag)) return "التحقق التلقائي من التحديثات";
                return "Auto-check for updates";
            case 0x7f030085: // gboard_patches_update_pref_autocheck_summary
                if ("ar".equals(languageTag)) return "التحقق من الإصدارات الجديدة عند فتح إعدادات لوحة المفاتيح";
                return "Check for new releases when opening Keyboard settings";
            case 0x7f030089: // gboard_patches_update_section_preferences
                if ("ar".equals(languageTag)) return "التفضيلات";
                return "Preferences";
            case 0x7f030088: // gboard_patches_update_section_info
                if ("ar".equals(languageTag)) return "معلومات البناء";
                return "Build Information";
            default:
                return null;
        }
    }

    static String quantityTemplate(int resId, String languageTag, int quantity) {
        return null;
    }
}
