package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaPlayer;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: renamed from: X.L6y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1605L6y {
    public static Bitmap A00(Bitmap bitmap, float f) {
        int iRint = (int) Math.rint(bitmap.getWidth() / f);
        int iRint2 = (int) Math.rint(bitmap.getHeight() / f);
        0fi.A00(bitmap);
        return Bitmap.createScaledBitmap(bitmap, iRint, iRint2, true);
    }

    public static SpannableStringBuilder A01(SpannableString spannableString, 5aO r4, Object obj, String str) {
        spannableString.setSpan(obj, 0, str.length(), 34);
        return new SpannableStringBuilder().append((CharSequence) 2ZT.A0I(r4, 2132029872)).append((CharSequence) " ").append((CharSequence) spannableString);
    }

    public static MN6 A02(BaseModelWithTree baseModelWithTree, BaseModelWithTree baseModelWithTree2) {
        return UOJ.A00(baseModelWithTree.A0F(3556653), baseModelWithTree2.A06(-1019779949), baseModelWithTree2.A06(-1106363674));
    }

    public static 1Rt A03(1Rt r6) {
        1Rt r7 = 2QL.A06(r6);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
        return 2QL.A0O(r7, new 1S9(jDoubleToRawLongBits), new 1S9(jDoubleToRawLongBits), new 1S9(jDoubleToRawLongBits), new 1S9(jDoubleToRawLongBits));
    }

    public static String A04(Date date, TimeZone timeZone, int i) {
        long time = date.getTime();
        csz.A0n(timeZone);
        if (i == 0) {
            return "";
        }
        int offset = TimeZone.getDefault().getOffset(time);
        int offset2 = timeZone.getOffset(time);
        return offset2 != offset ? 0SF.A0b(" ", C5204Mjg.A00(offset2 / 1000)) : "";
    }

    public static StringBuilder A05(Object obj, String str, String str2, boolean z) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(obj);
        sb.append(", threadId=");
        sb.append(str2);
        sb.append(", isE2ee=");
        sb.append(z);
        return sb;
    }

    public static List A06() {
        return Arrays.asList(new FeedbackBadOption(MCP.BAD_NOT_ACCURATE_CHIP, 2132029980), new FeedbackBadOption(MCP.BAD_NOT_RELEVANT_CHIP, 2132029981), new FeedbackBadOption(MCP.BAD_HARMFUL_OR_OFFENSIVE_CHIP, 2132029978), new FeedbackBadOption(MCP.BAD_OTHER_CHIP, 2132029985));
    }

    public static Set A07() {
        return 18r.A0O(new Integer[]{66, 62, 160, 23});
    }

    public static void A08(Canvas canvas, Paint paint, Path path, Rect rect, Path[] pathArr) {
        canvas.drawPath(path, paint);
        canvas.restore();
        canvas.save();
        canvas.translate(rect.right, rect.top);
        canvas.rotate(90.0f);
        canvas.drawPath(pathArr[1], paint);
        canvas.restore();
        canvas.save();
        canvas.translate(rect.right, rect.bottom);
        canvas.rotate(180.0f);
        canvas.drawPath(pathArr[2], paint);
        canvas.restore();
        canvas.save();
        canvas.translate(rect.left, rect.bottom);
        canvas.rotate(270.0f);
        canvas.drawPath(pathArr[3], paint);
        canvas.restore();
    }

    public static void A09(Path path, float f, float f2) {
        float fMin = Math.min(f, f2) + 0.5f;
        float f3 = 2.0f * fMin;
        RectF rectF = new RectF(0.0f, 0.0f, f3, f3);
        path.lineTo(0.0f, fMin);
        path.arcTo(rectF, 180.0f, 90.0f);
        path.close();
    }

    public static void A0A(1bk r3, MediaEditE2eeAttachment mediaEditE2eeAttachment, String str) {
        r3.A0F("attachment_message_timestamp", str);
        r3.A0J("content_type", mediaEditE2eeAttachment.A00);
        String str2 = mediaEditE2eeAttachment.A04;
        csz.A0q(str2, 0);
        r3.A0F("direct_path", str2);
        String str3 = mediaEditE2eeAttachment.A05;
        csz.A0q(str3, 0);
        r3.A0F("encrypted_hash", str3);
        String str4 = mediaEditE2eeAttachment.A06;
        csz.A0q(str4, 0);
        r3.A0F("media_key", str4);
        r3.A0F("media_key_timestamp", String.valueOf(mediaEditE2eeAttachment.A01));
        String str5 = mediaEditE2eeAttachment.A07;
        csz.A0q(str5, 0);
        r3.A0F("plaintext_hash", str5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A0B(ImmersiveVideoPlayerView immersiveVideoPlayerView) {
        ((MediaPlayer) immersiveVideoPlayerView.A0H.getValue()).start();
        immersiveVideoPlayerView.getHandler().postDelayed(immersiveVideoPlayerView.A0G, 50L);
        ImmersiveVideoPlayerView.A04(immersiveVideoPlayerView, 0Rv.A0C);
    }

    public static void A0C(Object obj, Object obj2, String str, String str2, StringBuilder sb) {
        sb.append(", biography=");
        sb.append(str);
        sb.append(", profileMetadata=");
        sb.append(obj);
        sb.append(", profileConnectionStatus=");
        sb.append(str2);
        sb.append(", facepile=");
        sb.append(obj2);
        sb.append(", relatedPosts=");
    }

    public static void A0D(AbstractMap abstractMap, Iterator it) {
        AbstractC4347MLs abstractC4347MLs = (AbstractC4347MLs) it.next();
        if (abstractC4347MLs instanceof C3984M7h) {
            C3984M7h c3984M7h = (C3984M7h) abstractC4347MLs;
            String str = c3984M7h.A01;
            if (str.length() != 0) {
                String str2 = c3984M7h.A00.A09;
                if (abstractMap.containsKey(str)) {
                    return;
                }
                abstractMap.put(str, str2);
            }
        }
    }
}
