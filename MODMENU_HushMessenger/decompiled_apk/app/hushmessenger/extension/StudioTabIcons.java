package app.hushmessenger.extension;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
final class StudioTabIcons {
    private StudioTabIcons() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[ORIG_RETURN, RETURN] */
    static String label(String str) {
        switch (kind(str)) {
            case "people":
                return "Bạn bè";
            case "bell":
                return "Thông báo";
            case "menu":
                return "Menu";
            case "spark":
                return "Tin";
            default:
                return "Đoạn chat";
        }
    }

    private static String kind(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        if (upperCase.contains("MENU") || upperCase.contains("SETTINGS")) {
            return "menu";
        }
        if (upperCase.contains("PEOPLE") || upperCase.contains("CONTACT")) {
            return "people";
        }
        if (upperCase.contains("NOTIF") || upperCase.contains("JEWEL") || upperCase.contains("ACTIVITY")) {
            return "bell";
        }
        if (upperCase.contains("STORY") || upperCase.contains("MUSE") || upperCase.contains("INSTANT") || upperCase.contains("AI")) {
            return "spark";
        }
        return "chat";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0136  */
    /* JADX WARN: Code duplicated, block: B:26:0x0172 A[LOOP:0: B:22:0x0166->B:26:0x0172, LOOP_END] */
    public static void draw(Canvas canvas, String str, float f, float f2, float f3, int i, Paint paint) {
        Paint paint2;
        int iSave = canvas.save();
        float f4 = 0.5f * f3;
        canvas.translate(f - f4, f2 - f4);
        float f5 = f3 / 24.0f;
        canvas.scale(f5, f5);
        paint.setShader(null);
        paint.setColor(i);
        paint.setStrokeWidth(1.9f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        switch (kind(str)) {
            case "people":
                canvas.drawCircle(9.0f, 8.0f, 3.0f, paint);
                canvas.drawArc(2.0f, 13.0f, 16.0f, 23.0f, 180.0f, 180.0f, false, paint);
                canvas.drawArc(13.0f, 5.0f, 19.0f, 11.0f, -95.0f, 185.0f, false, paint);
                canvas.drawArc(12.0f, 13.0f, 22.0f, 23.0f, 260.0f, 100.0f, false, paint);
                paint2 = paint;
                break;
            case "bell":
                canvas.drawArc(6.0f, 3.0f, 18.0f, 15.0f, 180.0f, 180.0f, false, paint);
                canvas.drawLine(6.0f, 9.0f, 6.0f, 15.0f, paint);
                canvas.drawLine(18.0f, 9.0f, 18.0f, 15.0f, paint);
                canvas.drawLine(4.0f, 18.0f, 20.0f, 18.0f, paint);
                canvas.drawLine(4.0f, 18.0f, 6.0f, 15.0f, paint);
                canvas.drawLine(20.0f, 18.0f, 18.0f, 15.0f, paint);
                canvas.drawArc(10.0f, 18.0f, 14.0f, 22.0f, 25.0f, 130.0f, false, paint);
                paint2 = paint;
                break;
            case "menu":
                paint2 = paint;
                canvas.drawLine(3.0f, 6.0f, 21.0f, 6.0f, paint2);
                canvas.drawLine(3.0f, 12.0f, 21.0f, 12.0f, paint2);
                canvas.drawLine(3.0f, 18.0f, 21.0f, 18.0f, paint2);
                break;
            case "spark":
                canvas.drawLine(12.0f, 3.0f, 12.0f, 21.0f, paint);
                paint2 = paint;
                canvas.drawLine(3.0f, 12.0f, 21.0f, 12.0f, paint2);
                canvas.drawLine(6.0f, 6.0f, 18.0f, 18.0f, paint2);
                canvas.drawLine(18.0f, 6.0f, 6.0f, 18.0f, paint2);
                break;
            default:
                canvas.drawRoundRect(2.0f, 3.0f, 22.0f, 19.0f, 6.0f, 6.0f, paint);
                paint2 = paint;
                canvas.drawLine(7.0f, 19.0f, 6.0f, 22.0f, paint2);
                canvas.drawLine(6.0f, 22.0f, 11.0f, 19.0f, paint2);
                paint2.setStyle(Paint.Style.FILL);
                for (int i2 = 0; i2 < 3; i2++) {
                    canvas.drawCircle((i2 * 4) + 8, 11.0f, 1.0f, paint2);
                }
                break;
        }
        paint2.setStyle(Paint.Style.FILL);
        canvas.restoreToCount(iSave);
    }
}
