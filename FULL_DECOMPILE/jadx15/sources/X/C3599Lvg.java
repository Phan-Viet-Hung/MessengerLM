package X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3599Lvg extends 1NX {
    public static final CallerContext A0B = CallerContext.A0A("InboxTrayTiledStoryPreviewPog");
    public final FbUserSession A00;
    public final 2Bl A01;
    public final 62p A02;
    public final 7Gy A03;
    public final 4sN A04;
    public final 2UQ A05;
    public final 2ow A06;
    public final 2lF A07;
    public final MigColorScheme A08;
    public final 23E A09;
    public final boolean A0A;

    public C3599Lvg(FbUserSession fbUserSession, 2Bl r2, 62p r3, 7Gy r4, 4sN r5, 2UQ r6, 2ow r7, 2lF r8, MigColorScheme migColorScheme, 23E r10, boolean z) {
        csz.A0h(r10);
        this.A00 = fbUserSession;
        this.A03 = r4;
        this.A05 = r6;
        this.A08 = migColorScheme;
        this.A09 = r10;
        this.A04 = r5;
        this.A02 = r3;
        this.A07 = r8;
        this.A01 = r2;
        this.A06 = r7;
        this.A0A = z;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    public static final void A03(FbUserSession fbUserSession, C3599Lvg c3599Lvg, 2lF r14, Integer num) {
        User userA08;
        2UQ r0;
        MontageBucketPreview montageBucketPreview;
        int i;
        RankingLoggingItem rankingLoggingItem;
        boolean zA0A;
        boolean z;
        InboxTrackableItem inboxTrackableItemC7E;
        String str;
        7Gy r1 = c3599Lvg.A03;
        Long lA0A = null;
        if (r1 != null) {
            userA08 = r1.A08();
            if (userA08 != null) {
                str = userA08.A18;
                if (str != null) {
                    lA0A = 39F.A0A(str);
                }
            }
        } else {
            2UQ r2 = c3599Lvg.A05;
            if (r2 != null) {
                userA08 = r2.A05;
                str = userA08.A18;
                if (str != null) {
                    lA0A = 39F.A0A(str);
                }
            }
        }
        7J0 r5 = null;
        if ((r1 != null && (montageBucketPreview = r1.A08) != null) || ((r0 = c3599Lvg.A05) != null && (montageBucketPreview = r0.A03) != null)) {
            r5 = new 7J0(montageBucketPreview);
        }
        if (r1 == null || (inboxTrackableItemC7E = r1.C7E()) == null) {
            i = 0;
            if (r1 == null) {
                rankingLoggingItem = null;
                zA0A = false;
                z = false;
            }
            4HX.A0t().execute(new NCE(fbUserSession, rankingLoggingItem, c3599Lvg, r5, r14, num, lA0A, i, zA0A, z));
        }
        i = inboxTrackableItemC7E.A02;
        rankingLoggingItem = r1.A04;
        zA0A = r1.A0A();
        z = r1.A0F;
        4HX.A0t().execute(new NCE(fbUserSession, rankingLoggingItem, c3599Lvg, r5, r14, num, lA0A, i, zA0A, z));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:107:0x0235 A[Catch: Exception -> 0x0240, TryCatch #0 {Exception -> 0x0240, blocks: (B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:134:0x01bf, outer: #1, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0239 A[Catch: Exception -> 0x0240, TryCatch #0 {Exception -> 0x0240, blocks: (B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:134:0x01bf, outer: #1, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x023e  */
    /* JADX WARN: Code duplicated, block: B:117:0x025c A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0395 A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0410 A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9 A[Catch: Exception -> 0x0450, PHI: r36
      0x00b9: PHI (r36v5 X.2qm) = (r36v1 X.2qm), (r36v6 X.2qm) binds: [B:30:0x00b7, B:35:0x00c6] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc A[Catch: Exception -> 0x0450, PHI: r27 r36
      0x00dc: PHI (r27v2 com.facebook.user.model.UserKey) = 
      (r27v0 com.facebook.user.model.UserKey)
      (r27v3 com.facebook.user.model.UserKey)
      (r27v4 com.facebook.user.model.UserKey)
     binds: [B:30:0x00b7, B:44:0x00d8, B:38:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x00dc: PHI (r36v4 X.2qm) = (r36v1 X.2qm), (r36v5 X.2qm), (r36v5 X.2qm) binds: [B:30:0x00b7, B:44:0x00d8, B:38:0x00cb] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1 A[Catch: Exception -> 0x0450, PHI: r5 r27 r36
      0x00f1: PHI (r5v5 com.facebook.user.model.User) = (r5v23 com.facebook.user.model.User), (r5v24 com.facebook.user.model.User) binds: [B:46:0x00e0, B:37:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r27v1 com.facebook.user.model.UserKey) = (r27v2 com.facebook.user.model.UserKey), (r27v4 com.facebook.user.model.UserKey) binds: [B:46:0x00e0, B:37:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r36v2 X.2qm) = (r36v4 X.2qm), (r36v5 X.2qm) binds: [B:46:0x00e0, B:37:0x00c9] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9 A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0105 A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0116 A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:63:0x011e  */
    /* JADX WARN: Code duplicated, block: B:64:0x011f A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0123 A[Catch: Exception -> 0x0450, TryCatch #1 {Exception -> 0x0450, blocks: (B:16:0x0094, B:18:0x0098, B:20:0x009c, B:34:0x00c4, B:31:0x00b9, B:33:0x00bd, B:45:0x00dc, B:47:0x00e2, B:49:0x00f1, B:51:0x00f9, B:70:0x012c, B:72:0x0130, B:73:0x0132, B:76:0x016e, B:115:0x024a, B:117:0x025c, B:118:0x0264, B:120:0x0395, B:122:0x0399, B:123:0x03c2, B:124:0x0410, B:114:0x0241, B:64:0x011f, B:66:0x0123, B:68:0x0127, B:53:0x00ff, B:55:0x0105, B:57:0x010b, B:59:0x0111, B:60:0x0116, B:40:0x00ce, B:42:0x00d4, B:44:0x00d8, B:126:0x0449, B:29:0x00b3, B:22:0x00a3, B:24:0x00a9, B:26:0x00ad, B:28:0x00b1, B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:135:0x0094, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:75:0x016b  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c1 A[Catch: Exception -> 0x0240, TRY_ENTER, TryCatch #0 {Exception -> 0x0240, blocks: (B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:134:0x01bf, outer: #1, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01ca A[Catch: Exception -> 0x0240, TryCatch #0 {Exception -> 0x0240, blocks: (B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:134:0x01bf, outer: #1, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ce A[Catch: Exception -> 0x0240, TryCatch #0 {Exception -> 0x0240, blocks: (B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:134:0x01bf, outer: #1, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e2 A[Catch: Exception -> 0x0240, PHI: r5
      0x01e2: PHI (r5v15 com.facebook.messaging.montage.model.MontageCard) = 
      (r5v8 com.facebook.messaging.montage.model.MontageCard)
      (r5v8 com.facebook.messaging.montage.model.MontageCard)
      (r5v19 com.facebook.messaging.montage.model.MontageCard)
     binds: [B:80:0x01cc, B:82:0x01d2, B:85:0x01da] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0240, blocks: (B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:134:0x01bf, outer: #1, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ec A[Catch: Exception -> 0x0240, TryCatch #0 {Exception -> 0x0240, blocks: (B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:134:0x01bf, outer: #1, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01f9 A[Catch: Exception -> 0x0240, TryCatch #0 {Exception -> 0x0240, blocks: (B:78:0x01c1, B:79:0x01ca, B:81:0x01ce, B:85:0x01da, B:86:0x01e2, B:88:0x01ec, B:90:0x01f9, B:92:0x01fd, B:94:0x0205, B:96:0x020d, B:98:0x0215, B:100:0x021d, B:102:0x0221, B:106:0x022d, B:107:0x0235, B:109:0x0239, B:104:0x0227, B:83:0x01d4), top: B:134:0x01bf, outer: #1, inners: #2, #3 }] */
    public 1Jx render(2Gk r87) throws 0Up {
        int iA00;
        Interpolator interpolatorA00;
        2qm r36;
        UserKey userKeyA09;
        User userA08;
        Name name;
        String str;
        String strA00;
        String strA01;
        2UQ r0;
        MontageCard montageCardA04;
        MontageBucketPreview montageBucketPreview;
        MigColorScheme migColorScheme;
        2ow r7;
        L86 l86;
        String str2;
        ImmutableList immutableListA01;
        Attachment attachment;
        ImageData imageData;
        VideoData videoData;
        AttachmentImageMap attachmentImageMap;
        ImageUrl imageUrlA00;
        String str3;
        MontageBucketPreview montageBucketPreview2;
        2UQ r1;
        User userA09;
        String str4;
        1PS r4 = Fv3.A0N(r87);
        Context context = r4.A0B;
        r87.A09(229901842, 0);
        try {
            FbUserSession fbUserSession = this.A00;
            3ZD r10 = (3ZD) 2Gp.A00(r87, C6569NMr.A03(context, this, 120), new Object[]{fbUserSession, context, this.A09});
            r87.A07();
            r87.A09(229901843, 0);
            2Vu r9 = AbstractC1602L6v.A0X(r87, L75.A04(50));
            r87.A09(229901844, 0);
            245 r5 = (245) L75.A02(r87, new Object[0], 51);
            r87.A07();
            r87.A09(229901845, 0);
            boolean zA1X = Fv8.A1X(r87, C6569NMr.A03(r5, this, 119), new Object[]{fbUserSession});
            if (zA1X) {
                Interpolator interpolator = 7Ic.A00;
                iA00 = 6HN.A07.A00();
                interpolatorA00 = AbstractC1626L7t.A00(0Rv.A00);
            } else {
                iA00 = 150;
                interpolatorA00 = 7Ic.A00;
            }
            r87.A09(229901846, 0);
            2mN r2 = Fv3.A0X("press");
            r2.A04(2ae.A05);
            Fv3.A1F(interpolatorA00, r2, iA00);
            2mc.A00(r87, r2);
            r87.A07();
            try {
                7Gy r3 = this.A03;
                if (r3 != null) {
                    if ((r3.A0A() || r3.A0F) && !this.A0A) {
                        r36 = 2qm.A03;
                    }
                    userKeyA09 = r3.A09();
                    if (userKeyA09 == null) {
                        r1 = this.A05;
                        if (r1 != null) {
                            userA08 = r1.A05;
                            userKeyA09 = userA08.A0p;
                            if (r3 != null) {
                            }
                            name = userA08.A0b;
                            str = name.firstName;
                            strA00 = str;
                            if (str != null || strA00.length() == 0) {
                                if (userA08.A0C() || !((strA01 = name.A00()) == null || strA01.length() == 0)) {
                                    strA00 = name.A00();
                                } else {
                                    strA00 = userA08.A1T;
                                }
                            }
                            if (strA00 != null) {
                                if (r3 != null || (montageBucketPreview2 = r3.A08) == null) {
                                    r0 = this.A05;
                                    if (r0 != null || (montageBucketPreview = r0.A03) == null) {
                                        montageCardA04 = null;
                                    } else {
                                        montageCardA04 = montageBucketPreview.A07;
                                    }
                                } else {
                                    montageCardA04 = montageBucketPreview2.A07;
                                }
                                20X r14 = 1Rt.A02;
                                1Rt r59 = 20Y.A0c(2QL.A0Q(r14, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), false);
                                2JS r64 = 2JS.A06;
                                ArrayList arrayListA0z = 001.A0z();
                                float f = r10.A01;
                                1Rt r6 = Fv5.A0P(r14, f);
                                float f2 = r10.A00;
                                1Rt r76 = 2QR.A06(2QR.A07(20Y.A0W(20Y.A0V(C6614NOl.A00(4bK.A01(r4, 20Y.A0E(2QL.A0U(Fv6.A0J(r6, f2), 2ZX.A03), 4HX.A1X(r9) ? 0.9f : 1.0f), "press"), this, 150), C6616NOn.A02(r87, this, 80)), new Q4B(4, r9, zA1X)), C6614NOl.A03(this, 151), 0.0f, 0.0f), C6614NOl.A03(this, 152), 0.0f, 0.0f);
                                ArrayList arrayListA0z2 = 001.A0z();
                                migColorScheme = this.A08;
                                arrayListA0z2.add(new GWu((1Jx) null, migColorScheme, f, f2));
                                try {
                                    if (montageCardA04 == null) {
                                        str2 = montageCardA04.A0L;
                                        if (str2 != null || str2.length() <= 0) {
                                            immutableListA01 = montageCardA04.A01();
                                            if (immutableListA01.isEmpty()) {
                                                Object objA0x = QJb.A0x(immutableListA01);
                                                csz.A0a(objA0x);
                                                attachment = (Attachment) objA0x;
                                                imageData = attachment.A07;
                                                if (imageData != null || (attachmentImageMap = imageData.A03) == null || (((imageUrlA00 = attachmentImageMap.A00(337.A05)) == null && (imageUrlA00 = attachmentImageMap.A00(337.A04)) == null && (imageUrlA00 = attachmentImageMap.A00(337.A03)) == null && (imageUrlA00 = attachmentImageMap.A00(337.A02)) == null) || (str3 = imageUrlA00.A02) == null || str3.length() <= 0)) {
                                                    videoData = attachment.A08;
                                                    if (videoData != null || (montageCardA04 = videoData.A0C) == null) {
                                                    }
                                                } else {
                                                    try {
                                                        montageCardA04 = 09E.A04(str3);
                                                    } catch (Exception e) {
                                                        0sS.A0N("InboxTrayTiledStoryPreviewPog", e, "parseUriSafely returned null");
                                                        videoData = attachment.A08;
                                                        if (videoData != null) {
                                                            montageCardA04 = null;
                                                        } else {
                                                            montageCardA04 = null;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            try {
                                                montageCardA04 = 09E.A04(str2);
                                            } catch (Exception e2) {
                                                0sS.A0N("InboxTrayTiledStoryPreviewPog", e2, "parseUriSafely returned null");
                                                immutableListA01 = montageCardA04.A01();
                                                if (immutableListA01.isEmpty()) {
                                                    montageCardA04 = null;
                                                } else {
                                                    Object objA0x2 = QJb.A0x(immutableListA01);
                                                    csz.A0a(objA0x2);
                                                    attachment = (Attachment) objA0x2;
                                                    imageData = attachment.A07;
                                                    if (imageData != null) {
                                                        videoData = attachment.A08;
                                                        if (videoData != null) {
                                                            montageCardA04 = null;
                                                        } else {
                                                            montageCardA04 = null;
                                                        }
                                                    } else {
                                                        videoData = attachment.A08;
                                                        if (videoData != null) {
                                                            montageCardA04 = null;
                                                        } else {
                                                            montageCardA04 = null;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        long jA03 = Fv3.A03(f);
                                        int iFzs = r87.Fzs(jA03);
                                        long jA04 = Fv3.A03(f2);
                                        int iFzs2 = r87.Fzs(jA04);
                                        if (montageCardA04 == null) {
                                            0sS.A0E("InboxTrayTiledStoryPreviewPog", "createStoryPreviewImage imageUri null");
                                        }
                                        1Rt r8 = 2QL.A06(r14);
                                        long jA07 = ANS.A07();
                                        1Rt r38 = 2H1.A09(2H1.A0E(Fv8.A0V(r8, jA07), jA03), jA04);
                                        ArrayList arrayListA0z3 = 001.A0z();
                                        8f2 r11 = Fv4.A0D(montageCardA04, r4);
                                        r11.A28(A0B);
                                        2Qr r12 = new 2Qr(2Qp.A0i);
                                        r12.A02(migColorScheme.C41());
                                        r12.A0a = true;
                                        r12.A00(migColorScheme.C41());
                                        r12.A0Y = true;
                                        r12.A0O = new 8ve(iFzs, iFzs2, 2048.0f, 0.6666667f);
                                        Fv3.A1M(r12, AbstractC1601L6u.A04(r87, 12.0f));
                                        r12.A01 = 0;
                                        ANS.A1A(r11, r12);
                                        r11.A0f(f);
                                        r11.A0S(f2);
                                        ANS.A1B(r11, arrayListA0z3);
                                        1Rt r39 = 2H1.A09(2H1.A0E(Fv8.A0V(AbstractC1601L6u.A0X(r14, new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2), jA07), jA03), jA04);
                                        ArrayList arrayListA0z4 = 001.A0z();
                                        C3373Ls1 c3373Ls1 = new C3373Ls1();
                                        c3373Ls1.A05 = migColorScheme;
                                        c3373Ls1.A04 = f;
                                        c3373Ls1.A02 = f2;
                                        c3373Ls1.A03 = 12.0f;
                                        c3373Ls1.A00 = 48.0f;
                                        c3373Ls1.A01 = 40.0f;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z4.add(c3373Ls1);
                                        1Rt r66 = Fv8.A0V(AbstractC1601L6u.A0X(r14, new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false), arrayListA0z2), 2J6.A07());
                                        ArrayList arrayListA0z5 = 001.A0z();
                                        arrayListA0z5.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, 2sV.A04, 2sZ.A02, r36, 2qm.A09, 2sY.A05, migColorScheme, userKeyA09, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                                        1Rt r13 = AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r14, new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false), arrayListA0z2), 2J6.A08());
                                        ArrayList arrayListA0z6 = 001.A0z();
                                        r7 = this.A06;
                                        if (r7 != null || this.A0A) {
                                            l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                        } else {
                                            2QF r15 = 2QF.A0C;
                                            2QF r16 = 2QF.A0F;
                                            20V r17 = 20V.A0A;
                                            l86 = new L86();
                                            l86.A08 = strA00;
                                            l86.A07 = migColorScheme;
                                            l86.A06 = r7;
                                            l86.A01 = 0;
                                            l86.A0B = false;
                                            l86.A0A = true;
                                            l86.A04 = r15;
                                            l86.A03 = r16;
                                            l86.A09 = true;
                                            l86.A02 = r14;
                                            l86.A05 = r17;
                                            l86.A00 = 1;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                        arrayListA0z6.add(l86);
                                        arrayListA0z2.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                                        arrayListA0z.add(new 2IP(r76, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                                        return new 2JV(r59, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r64, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                                    }
                                    0sS.A0E("InboxTrayTiledStoryPreviewPog", "getImageUriFromMontageCard returned null, montageCard is null");
                                    montageCardA04 = null;
                                } catch (Exception e3) {
                                    0sS.A0N("InboxTrayTiledStoryPreviewPog", e3, "getImageUriFromMontageCard returned null");
                                    montageCardA04 = null;
                                }
                                long jA05 = Fv3.A03(f);
                                int iFzs3 = r87.Fzs(jA05);
                                long jA06 = Fv3.A03(f2);
                                int iFzs4 = r87.Fzs(jA06);
                                if (montageCardA04 == null) {
                                    0sS.A0E("InboxTrayTiledStoryPreviewPog", "createStoryPreviewImage imageUri null");
                                }
                                1Rt r18 = 2QL.A06(r14);
                                long jA08 = ANS.A07();
                                1Rt r310 = 2H1.A09(2H1.A0E(Fv8.A0V(r18, jA08), jA05), jA06);
                                ArrayList arrayListA0z7 = 001.A0z();
                                8f2 r19 = Fv4.A0D(montageCardA04, r4);
                                r19.A28(A0B);
                                2Qr r110 = new 2Qr(2Qp.A0i);
                                r110.A02(migColorScheme.C41());
                                r110.A0a = true;
                                r110.A00(migColorScheme.C41());
                                r110.A0Y = true;
                                r110.A0O = new 8ve(iFzs3, iFzs4, 2048.0f, 0.6666667f);
                                Fv3.A1M(r110, AbstractC1601L6u.A04(r87, 12.0f));
                                r110.A01 = 0;
                                ANS.A1A(r19, r110);
                                r19.A0f(f);
                                r19.A0S(f2);
                                ANS.A1B(r19, arrayListA0z7);
                                1Rt r311 = 2H1.A09(2H1.A0E(Fv8.A0V(AbstractC1601L6u.A0X(r14, new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false), arrayListA0z2), jA08), jA05), jA06);
                                ArrayList arrayListA0z8 = 001.A0z();
                                C3373Ls1 c3373Ls2 = new C3373Ls1();
                                c3373Ls2.A05 = migColorScheme;
                                c3373Ls2.A04 = f;
                                c3373Ls2.A02 = f2;
                                c3373Ls2.A03 = 12.0f;
                                c3373Ls2.A00 = 48.0f;
                                c3373Ls2.A01 = 40.0f;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z8.add(c3373Ls2);
                                1Rt r67 = Fv8.A0V(AbstractC1601L6u.A0X(r14, new 2IP(r311, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false), arrayListA0z2), 2J6.A07());
                                ArrayList arrayListA0z9 = 001.A0z();
                                arrayListA0z9.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, 2sV.A04, 2sZ.A02, r36, 2qm.A09, 2sY.A05, migColorScheme, userKeyA09, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                                1Rt r111 = AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r14, new 2IP(r67, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false), arrayListA0z2), 2J6.A08());
                                ArrayList arrayListA0z10 = 001.A0z();
                                r7 = this.A06;
                                if (r7 != null) {
                                    l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                } else {
                                    l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                }
                                arrayListA0z10.add(l86);
                                arrayListA0z2.add(new 2IP(r111, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
                                arrayListA0z.add(new 2IP(r76, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                                return new 2JV(r59, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r64, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                        } else {
                            if (r3 != null || (userA09 = r3.A08()) == null || (str4 = userA09.A18) == null) {
                                return Fv8.A0a(1Rt.A02, false);
                            }
                            userKeyA09 = UserKey.A01(str4);
                        }
                        userA08 = r3.A08();
                        if (userA08 != null) {
                            name = userA08.A0b;
                            str = name.firstName;
                            strA00 = str;
                            if (str != null) {
                                if (userA08.A0C()) {
                                    strA00 = name.A00();
                                } else {
                                    strA00 = name.A00();
                                }
                            } else if (userA08.A0C()) {
                                strA00 = name.A00();
                            } else {
                                strA00 = name.A00();
                            }
                            if (strA00 != null) {
                                if (r3 != null) {
                                    r0 = this.A05;
                                    if (r0 != null) {
                                        montageCardA04 = null;
                                    } else {
                                        montageCardA04 = null;
                                    }
                                } else {
                                    r0 = this.A05;
                                    if (r0 != null) {
                                        montageCardA04 = null;
                                    } else {
                                        montageCardA04 = null;
                                    }
                                }
                                20X r112 = 1Rt.A02;
                                1Rt r510 = 20Y.A0c(2QL.A0Q(r112, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), false);
                                2JS r65 = 2JS.A06;
                                ArrayList arrayListA0z11 = 001.A0z();
                                float f3 = r10.A01;
                                1Rt r20 = Fv5.A0P(r112, f3);
                                float f4 = r10.A00;
                                1Rt r77 = 2QR.A06(2QR.A07(20Y.A0W(20Y.A0V(C6614NOl.A00(4bK.A01(r4, 20Y.A0E(2QL.A0U(Fv6.A0J(r20, f4), 2ZX.A03), 4HX.A1X(r9) ? 0.9f : 1.0f), "press"), this, 150), C6616NOn.A02(r87, this, 80)), new Q4B(4, r9, zA1X)), C6614NOl.A03(this, 151), 0.0f, 0.0f), C6614NOl.A03(this, 152), 0.0f, 0.0f);
                                ArrayList arrayListA0z12 = 001.A0z();
                                migColorScheme = this.A08;
                                arrayListA0z12.add(new GWu((1Jx) null, migColorScheme, f3, f4));
                                if (montageCardA04 == null) {
                                    str2 = montageCardA04.A0L;
                                    if (str2 != null) {
                                        immutableListA01 = montageCardA04.A01();
                                        if (immutableListA01.isEmpty()) {
                                            Object objA0x3 = QJb.A0x(immutableListA01);
                                            csz.A0a(objA0x3);
                                            attachment = (Attachment) objA0x3;
                                            imageData = attachment.A07;
                                            if (imageData != null) {
                                                videoData = attachment.A08;
                                                if (videoData != null) {
                                                }
                                            } else {
                                                videoData = attachment.A08;
                                                if (videoData != null) {
                                                }
                                            }
                                        }
                                    } else {
                                        immutableListA01 = montageCardA04.A01();
                                        if (immutableListA01.isEmpty()) {
                                            Object objA0x4 = QJb.A0x(immutableListA01);
                                            csz.A0a(objA0x4);
                                            attachment = (Attachment) objA0x4;
                                            imageData = attachment.A07;
                                            if (imageData != null) {
                                                videoData = attachment.A08;
                                                if (videoData != null) {
                                                }
                                            } else {
                                                videoData = attachment.A08;
                                                if (videoData != null) {
                                                }
                                            }
                                        }
                                    }
                                    long jA09 = Fv3.A03(f3);
                                    int iFzs5 = r87.Fzs(jA09);
                                    long jA010 = Fv3.A03(f4);
                                    int iFzs6 = r87.Fzs(jA010);
                                    if (montageCardA04 == null) {
                                        0sS.A0E("InboxTrayTiledStoryPreviewPog", "createStoryPreviewImage imageUri null");
                                    }
                                    1Rt r113 = 2QL.A06(r112);
                                    long jA011 = ANS.A07();
                                    1Rt r312 = 2H1.A09(2H1.A0E(Fv8.A0V(r113, jA011), jA09), jA010);
                                    ArrayList arrayListA0z13 = 001.A0z();
                                    8f2 r114 = Fv4.A0D(montageCardA04, r4);
                                    r114.A28(A0B);
                                    2Qr r115 = new 2Qr(2Qp.A0i);
                                    r115.A02(migColorScheme.C41());
                                    r115.A0a = true;
                                    r115.A00(migColorScheme.C41());
                                    r115.A0Y = true;
                                    r115.A0O = new 8ve(iFzs5, iFzs6, 2048.0f, 0.6666667f);
                                    Fv3.A1M(r115, AbstractC1601L6u.A04(r87, 12.0f));
                                    r115.A01 = 0;
                                    ANS.A1A(r114, r115);
                                    r114.A0f(f3);
                                    r114.A0S(f4);
                                    ANS.A1B(r114, arrayListA0z13);
                                    1Rt r313 = 2H1.A09(2H1.A0E(Fv8.A0V(AbstractC1601L6u.A0X(r112, new 2IP(r312, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z13, false), arrayListA0z12), jA011), jA09), jA010);
                                    ArrayList arrayListA0z14 = 001.A0z();
                                    C3373Ls1 c3373Ls3 = new C3373Ls1();
                                    c3373Ls3.A05 = migColorScheme;
                                    c3373Ls3.A04 = f3;
                                    c3373Ls3.A02 = f4;
                                    c3373Ls3.A03 = 12.0f;
                                    c3373Ls3.A00 = 48.0f;
                                    c3373Ls3.A01 = 40.0f;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z14.add(c3373Ls3);
                                    1Rt r68 = Fv8.A0V(AbstractC1601L6u.A0X(r112, new 2IP(r313, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z14, false), arrayListA0z12), 2J6.A07());
                                    ArrayList arrayListA0z15 = 001.A0z();
                                    arrayListA0z15.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, 2sV.A04, 2sZ.A02, r36, 2qm.A09, 2sY.A05, migColorScheme, userKeyA09, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                                    1Rt r116 = AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r112, new 2IP(r68, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z15, false), arrayListA0z12), 2J6.A08());
                                    ArrayList arrayListA0z16 = 001.A0z();
                                    r7 = this.A06;
                                    if (r7 != null) {
                                        l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                    } else {
                                        l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                    }
                                    arrayListA0z16.add(l86);
                                    arrayListA0z12.add(new 2IP(r116, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z16, false));
                                    arrayListA0z11.add(new 2IP(r77, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
                                    return new 2JV(r510, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r65, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false);
                                }
                                0sS.A0E("InboxTrayTiledStoryPreviewPog", "getImageUriFromMontageCard returned null, montageCard is null");
                                montageCardA04 = null;
                                long jA012 = Fv3.A03(f3);
                                int iFzs7 = r87.Fzs(jA012);
                                long jA013 = Fv3.A03(f4);
                                int iFzs8 = r87.Fzs(jA013);
                                if (montageCardA04 == null) {
                                    0sS.A0E("InboxTrayTiledStoryPreviewPog", "createStoryPreviewImage imageUri null");
                                }
                                1Rt r117 = 2QL.A06(r112);
                                long jA014 = ANS.A07();
                                1Rt r314 = 2H1.A09(2H1.A0E(Fv8.A0V(r117, jA014), jA012), jA013);
                                ArrayList arrayListA0z17 = 001.A0z();
                                8f2 r118 = Fv4.A0D(montageCardA04, r4);
                                r118.A28(A0B);
                                2Qr r119 = new 2Qr(2Qp.A0i);
                                r119.A02(migColorScheme.C41());
                                r119.A0a = true;
                                r119.A00(migColorScheme.C41());
                                r119.A0Y = true;
                                r119.A0O = new 8ve(iFzs7, iFzs8, 2048.0f, 0.6666667f);
                                Fv3.A1M(r119, AbstractC1601L6u.A04(r87, 12.0f));
                                r119.A01 = 0;
                                ANS.A1A(r118, r119);
                                r118.A0f(f3);
                                r118.A0S(f4);
                                ANS.A1B(r118, arrayListA0z17);
                                1Rt r315 = 2H1.A09(2H1.A0E(Fv8.A0V(AbstractC1601L6u.A0X(r112, new 2IP(r314, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z17, false), arrayListA0z12), jA014), jA012), jA013);
                                ArrayList arrayListA0z18 = 001.A0z();
                                C3373Ls1 c3373Ls4 = new C3373Ls1();
                                c3373Ls4.A05 = migColorScheme;
                                c3373Ls4.A04 = f3;
                                c3373Ls4.A02 = f4;
                                c3373Ls4.A03 = 12.0f;
                                c3373Ls4.A00 = 48.0f;
                                c3373Ls4.A01 = 40.0f;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z18.add(c3373Ls4);
                                1Rt r69 = Fv8.A0V(AbstractC1601L6u.A0X(r112, new 2IP(r315, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z18, false), arrayListA0z12), 2J6.A07());
                                ArrayList arrayListA0z19 = 001.A0z();
                                arrayListA0z19.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, 2sV.A04, 2sZ.A02, r36, 2qm.A09, 2sY.A05, migColorScheme, userKeyA09, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                                1Rt r1110 = AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r112, new 2IP(r69, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z19, false), arrayListA0z12), 2J6.A08());
                                ArrayList arrayListA0z110 = 001.A0z();
                                r7 = this.A06;
                                if (r7 != null) {
                                    l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                } else {
                                    l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                }
                                arrayListA0z110.add(l86);
                                arrayListA0z12.add(new 2IP(r1110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z110, false));
                                arrayListA0z11.add(new 2IP(r77, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
                                return new 2JV(r510, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r65, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false);
                            }
                        }
                    } else {
                        userA08 = r3.A08();
                        if (userA08 != null) {
                            name = userA08.A0b;
                            str = name.firstName;
                            strA00 = str;
                            if (str != null) {
                                if (userA08.A0C()) {
                                    strA00 = name.A00();
                                } else {
                                    strA00 = name.A00();
                                }
                            } else if (userA08.A0C()) {
                                strA00 = name.A00();
                            } else {
                                strA00 = name.A00();
                            }
                            if (strA00 != null) {
                                if (r3 != null) {
                                    r0 = this.A05;
                                    if (r0 != null) {
                                        montageCardA04 = null;
                                    } else {
                                        montageCardA04 = null;
                                    }
                                } else {
                                    r0 = this.A05;
                                    if (r0 != null) {
                                        montageCardA04 = null;
                                    } else {
                                        montageCardA04 = null;
                                    }
                                }
                                20X r1111 = 1Rt.A02;
                                1Rt r511 = 20Y.A0c(2QL.A0Q(r1111, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), false);
                                2JS r610 = 2JS.A06;
                                ArrayList arrayListA0z111 = 001.A0z();
                                float f5 = r10.A01;
                                1Rt r21 = Fv5.A0P(r1111, f5);
                                float f6 = r10.A00;
                                1Rt r78 = 2QR.A06(2QR.A07(20Y.A0W(20Y.A0V(C6614NOl.A00(4bK.A01(r4, 20Y.A0E(2QL.A0U(Fv6.A0J(r21, f6), 2ZX.A03), 4HX.A1X(r9) ? 0.9f : 1.0f), "press"), this, 150), C6616NOn.A02(r87, this, 80)), new Q4B(4, r9, zA1X)), C6614NOl.A03(this, 151), 0.0f, 0.0f), C6614NOl.A03(this, 152), 0.0f, 0.0f);
                                ArrayList arrayListA0z112 = 001.A0z();
                                migColorScheme = this.A08;
                                arrayListA0z112.add(new GWu((1Jx) null, migColorScheme, f5, f6));
                                if (montageCardA04 == null) {
                                    str2 = montageCardA04.A0L;
                                    if (str2 != null) {
                                        immutableListA01 = montageCardA04.A01();
                                        if (immutableListA01.isEmpty()) {
                                            Object objA0x5 = QJb.A0x(immutableListA01);
                                            csz.A0a(objA0x5);
                                            attachment = (Attachment) objA0x5;
                                            imageData = attachment.A07;
                                            if (imageData != null) {
                                                videoData = attachment.A08;
                                                if (videoData != null) {
                                                }
                                            } else {
                                                videoData = attachment.A08;
                                                if (videoData != null) {
                                                }
                                            }
                                        }
                                    } else {
                                        immutableListA01 = montageCardA04.A01();
                                        if (immutableListA01.isEmpty()) {
                                            Object objA0x6 = QJb.A0x(immutableListA01);
                                            csz.A0a(objA0x6);
                                            attachment = (Attachment) objA0x6;
                                            imageData = attachment.A07;
                                            if (imageData != null) {
                                                videoData = attachment.A08;
                                                if (videoData != null) {
                                                }
                                            } else {
                                                videoData = attachment.A08;
                                                if (videoData != null) {
                                                }
                                            }
                                        }
                                    }
                                    long jA015 = Fv3.A03(f5);
                                    int iFzs9 = r87.Fzs(jA015);
                                    long jA016 = Fv3.A03(f6);
                                    int iFzs10 = r87.Fzs(jA016);
                                    if (montageCardA04 == null) {
                                        0sS.A0E("InboxTrayTiledStoryPreviewPog", "createStoryPreviewImage imageUri null");
                                    }
                                    1Rt r1112 = 2QL.A06(r1111);
                                    long jA017 = ANS.A07();
                                    1Rt r316 = 2H1.A09(2H1.A0E(Fv8.A0V(r1112, jA017), jA015), jA016);
                                    ArrayList arrayListA0z113 = 001.A0z();
                                    8f2 r1113 = Fv4.A0D(montageCardA04, r4);
                                    r1113.A28(A0B);
                                    2Qr r1114 = new 2Qr(2Qp.A0i);
                                    r1114.A02(migColorScheme.C41());
                                    r1114.A0a = true;
                                    r1114.A00(migColorScheme.C41());
                                    r1114.A0Y = true;
                                    r1114.A0O = new 8ve(iFzs9, iFzs10, 2048.0f, 0.6666667f);
                                    Fv3.A1M(r1114, AbstractC1601L6u.A04(r87, 12.0f));
                                    r1114.A01 = 0;
                                    ANS.A1A(r1113, r1114);
                                    r1113.A0f(f5);
                                    r1113.A0S(f6);
                                    ANS.A1B(r1113, arrayListA0z113);
                                    1Rt r317 = 2H1.A09(2H1.A0E(Fv8.A0V(AbstractC1601L6u.A0X(r1111, new 2IP(r316, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z113, false), arrayListA0z112), jA017), jA015), jA016);
                                    ArrayList arrayListA0z114 = 001.A0z();
                                    C3373Ls1 c3373Ls5 = new C3373Ls1();
                                    c3373Ls5.A05 = migColorScheme;
                                    c3373Ls5.A04 = f5;
                                    c3373Ls5.A02 = f6;
                                    c3373Ls5.A03 = 12.0f;
                                    c3373Ls5.A00 = 48.0f;
                                    c3373Ls5.A01 = 40.0f;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z114.add(c3373Ls5);
                                    1Rt r611 = Fv8.A0V(AbstractC1601L6u.A0X(r1111, new 2IP(r317, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z114, false), arrayListA0z112), 2J6.A07());
                                    ArrayList arrayListA0z115 = 001.A0z();
                                    arrayListA0z115.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, 2sV.A04, 2sZ.A02, r36, 2qm.A09, 2sY.A05, migColorScheme, userKeyA09, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                                    1Rt r1115 = AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r1111, new 2IP(r611, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z115, false), arrayListA0z112), 2J6.A08());
                                    ArrayList arrayListA0z116 = 001.A0z();
                                    r7 = this.A06;
                                    if (r7 != null) {
                                        l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                    } else {
                                        l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                    }
                                    arrayListA0z116.add(l86);
                                    arrayListA0z112.add(new 2IP(r1115, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z116, false));
                                    arrayListA0z111.add(new 2IP(r78, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z112, false));
                                    return new 2JV(r511, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r610, (2JR) null, (5tT) null, (String) null, arrayListA0z111, false);
                                }
                                0sS.A0E("InboxTrayTiledStoryPreviewPog", "getImageUriFromMontageCard returned null, montageCard is null");
                                montageCardA04 = null;
                                long jA018 = Fv3.A03(f5);
                                int iFzs11 = r87.Fzs(jA018);
                                long jA019 = Fv3.A03(f6);
                                int iFzs12 = r87.Fzs(jA019);
                                if (montageCardA04 == null) {
                                    0sS.A0E("InboxTrayTiledStoryPreviewPog", "createStoryPreviewImage imageUri null");
                                }
                                1Rt r1116 = 2QL.A06(r1111);
                                long jA0110 = ANS.A07();
                                1Rt r318 = 2H1.A09(2H1.A0E(Fv8.A0V(r1116, jA0110), jA018), jA019);
                                ArrayList arrayListA0z117 = 001.A0z();
                                8f2 r1117 = Fv4.A0D(montageCardA04, r4);
                                r1117.A28(A0B);
                                2Qr r1118 = new 2Qr(2Qp.A0i);
                                r1118.A02(migColorScheme.C41());
                                r1118.A0a = true;
                                r1118.A00(migColorScheme.C41());
                                r1118.A0Y = true;
                                r1118.A0O = new 8ve(iFzs11, iFzs12, 2048.0f, 0.6666667f);
                                Fv3.A1M(r1118, AbstractC1601L6u.A04(r87, 12.0f));
                                r1118.A01 = 0;
                                ANS.A1A(r1117, r1118);
                                r1117.A0f(f5);
                                r1117.A0S(f6);
                                ANS.A1B(r1117, arrayListA0z117);
                                1Rt r319 = 2H1.A09(2H1.A0E(Fv8.A0V(AbstractC1601L6u.A0X(r1111, new 2IP(r318, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z117, false), arrayListA0z112), jA0110), jA018), jA019);
                                ArrayList arrayListA0z118 = 001.A0z();
                                C3373Ls1 c3373Ls6 = new C3373Ls1();
                                c3373Ls6.A05 = migColorScheme;
                                c3373Ls6.A04 = f5;
                                c3373Ls6.A02 = f6;
                                c3373Ls6.A03 = 12.0f;
                                c3373Ls6.A00 = 48.0f;
                                c3373Ls6.A01 = 40.0f;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z118.add(c3373Ls6);
                                1Rt r612 = Fv8.A0V(AbstractC1601L6u.A0X(r1111, new 2IP(r319, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z118, false), arrayListA0z112), 2J6.A07());
                                ArrayList arrayListA0z119 = 001.A0z();
                                arrayListA0z119.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, 2sV.A04, 2sZ.A02, r36, 2qm.A09, 2sY.A05, migColorScheme, userKeyA09, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                                1Rt r1119 = AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r1111, new 2IP(r612, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z119, false), arrayListA0z112), 2J6.A08());
                                ArrayList arrayListA0z1110 = 001.A0z();
                                r7 = this.A06;
                                if (r7 != null) {
                                    l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                } else {
                                    l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                                }
                                arrayListA0z1110.add(l86);
                                arrayListA0z112.add(new 2IP(r1119, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1110, false));
                                arrayListA0z111.add(new 2IP(r78, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z112, false));
                                return new 2JV(r511, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r610, (2JR) null, (5tT) null, (String) null, arrayListA0z111, false);
                            }
                        }
                    }
                    0sS.A0E("InboxTrayTiledStoryPreviewPog", "getUserDisplayName returned null, cannot render component");
                    return Fv8.A0a(1Rt.A02, false);
                }
                if (this.A05 == null) {
                    return Fv8.A0a(1Rt.A02, false);
                }
                r36 = 2qm.A09;
                if (r3 == null) {
                    r1 = this.A05;
                    if (r1 != null) {
                        if (r3 != null) {
                        }
                        return Fv8.A0a(1Rt.A02, false);
                    }
                    userA08 = r1.A05;
                    userKeyA09 = userA08.A0p;
                    if (r3 != null) {
                    }
                    userA08 = r3.A08();
                    if (userA08 != null) {
                    }
                    0sS.A0E("InboxTrayTiledStoryPreviewPog", "getUserDisplayName returned null, cannot render component");
                    return Fv8.A0a(1Rt.A02, false);
                }
                userKeyA09 = r3.A09();
                if (userKeyA09 == null) {
                    r1 = this.A05;
                    if (r1 != null) {
                        if (r3 != null) {
                        }
                        return Fv8.A0a(1Rt.A02, false);
                    }
                    userA08 = r1.A05;
                    userKeyA09 = userA08.A0p;
                    if (r3 != null) {
                    }
                    userA08 = r3.A08();
                    if (userA08 != null) {
                    }
                } else {
                    userA08 = r3.A08();
                    if (userA08 != null) {
                    }
                }
                0sS.A0E("InboxTrayTiledStoryPreviewPog", "getUserDisplayName returned null, cannot render component");
                return Fv8.A0a(1Rt.A02, false);
                name = userA08.A0b;
                str = name.firstName;
                strA00 = str;
                if (str != null) {
                    if (userA08.A0C()) {
                        strA00 = name.A00();
                    } else {
                        strA00 = name.A00();
                    }
                } else if (userA08.A0C()) {
                    strA00 = name.A00();
                } else {
                    strA00 = name.A00();
                }
                if (strA00 != null) {
                    if (r3 != null) {
                        r0 = this.A05;
                        if (r0 != null) {
                            montageCardA04 = null;
                        } else {
                            montageCardA04 = null;
                        }
                    } else {
                        r0 = this.A05;
                        if (r0 != null) {
                            montageCardA04 = null;
                        } else {
                            montageCardA04 = null;
                        }
                    }
                    20X r11110 = 1Rt.A02;
                    1Rt r512 = 20Y.A0c(2QL.A0Q(r11110, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), false);
                    2JS r613 = 2JS.A06;
                    ArrayList arrayListA0z1111 = 001.A0z();
                    float f7 = r10.A01;
                    1Rt r22 = Fv5.A0P(r11110, f7);
                    float f8 = r10.A00;
                    1Rt r79 = 2QR.A06(2QR.A07(20Y.A0W(20Y.A0V(C6614NOl.A00(4bK.A01(r4, 20Y.A0E(2QL.A0U(Fv6.A0J(r22, f8), 2ZX.A03), 4HX.A1X(r9) ? 0.9f : 1.0f), "press"), this, 150), C6616NOn.A02(r87, this, 80)), new Q4B(4, r9, zA1X)), C6614NOl.A03(this, 151), 0.0f, 0.0f), C6614NOl.A03(this, 152), 0.0f, 0.0f);
                    ArrayList arrayListA0z1112 = 001.A0z();
                    migColorScheme = this.A08;
                    arrayListA0z1112.add(new GWu((1Jx) null, migColorScheme, f7, f8));
                    if (montageCardA04 == null) {
                        str2 = montageCardA04.A0L;
                        if (str2 != null) {
                            immutableListA01 = montageCardA04.A01();
                            if (immutableListA01.isEmpty()) {
                                Object objA0x7 = QJb.A0x(immutableListA01);
                                csz.A0a(objA0x7);
                                attachment = (Attachment) objA0x7;
                                imageData = attachment.A07;
                                if (imageData != null) {
                                    videoData = attachment.A08;
                                    if (videoData != null) {
                                    }
                                } else {
                                    videoData = attachment.A08;
                                    if (videoData != null) {
                                    }
                                }
                            }
                        } else {
                            immutableListA01 = montageCardA04.A01();
                            if (immutableListA01.isEmpty()) {
                                Object objA0x8 = QJb.A0x(immutableListA01);
                                csz.A0a(objA0x8);
                                attachment = (Attachment) objA0x8;
                                imageData = attachment.A07;
                                if (imageData != null) {
                                    videoData = attachment.A08;
                                    if (videoData != null) {
                                    }
                                } else {
                                    videoData = attachment.A08;
                                    if (videoData != null) {
                                    }
                                }
                            }
                        }
                        long jA0111 = Fv3.A03(f7);
                        int iFzs13 = r87.Fzs(jA0111);
                        long jA0112 = Fv3.A03(f8);
                        int iFzs14 = r87.Fzs(jA0112);
                        if (montageCardA04 == null) {
                            0sS.A0E("InboxTrayTiledStoryPreviewPog", "createStoryPreviewImage imageUri null");
                        }
                        1Rt r11111 = 2QL.A06(r11110);
                        long jA0113 = ANS.A07();
                        1Rt r3110 = 2H1.A09(2H1.A0E(Fv8.A0V(r11111, jA0113), jA0111), jA0112);
                        ArrayList arrayListA0z1113 = 001.A0z();
                        8f2 r11112 = Fv4.A0D(montageCardA04, r4);
                        r11112.A28(A0B);
                        2Qr r11113 = new 2Qr(2Qp.A0i);
                        r11113.A02(migColorScheme.C41());
                        r11113.A0a = true;
                        r11113.A00(migColorScheme.C41());
                        r11113.A0Y = true;
                        r11113.A0O = new 8ve(iFzs13, iFzs14, 2048.0f, 0.6666667f);
                        Fv3.A1M(r11113, AbstractC1601L6u.A04(r87, 12.0f));
                        r11113.A01 = 0;
                        ANS.A1A(r11112, r11113);
                        r11112.A0f(f7);
                        r11112.A0S(f8);
                        ANS.A1B(r11112, arrayListA0z1113);
                        1Rt r3111 = 2H1.A09(2H1.A0E(Fv8.A0V(AbstractC1601L6u.A0X(r11110, new 2IP(r3110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1113, false), arrayListA0z1112), jA0113), jA0111), jA0112);
                        ArrayList arrayListA0z1114 = 001.A0z();
                        C3373Ls1 c3373Ls7 = new C3373Ls1();
                        c3373Ls7.A05 = migColorScheme;
                        c3373Ls7.A04 = f7;
                        c3373Ls7.A02 = f8;
                        c3373Ls7.A03 = 12.0f;
                        c3373Ls7.A00 = 48.0f;
                        c3373Ls7.A01 = 40.0f;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z1114.add(c3373Ls7);
                        1Rt r614 = Fv8.A0V(AbstractC1601L6u.A0X(r11110, new 2IP(r3111, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1114, false), arrayListA0z1112), 2J6.A07());
                        ArrayList arrayListA0z1115 = 001.A0z();
                        arrayListA0z1115.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, 2sV.A04, 2sZ.A02, r36, 2qm.A09, 2sY.A05, migColorScheme, userKeyA09, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                        1Rt r11114 = AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r11110, new 2IP(r614, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1115, false), arrayListA0z1112), 2J6.A08());
                        ArrayList arrayListA0z1116 = 001.A0z();
                        r7 = this.A06;
                        if (r7 != null) {
                            l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                        } else {
                            l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                        }
                        arrayListA0z1116.add(l86);
                        arrayListA0z1112.add(new 2IP(r11114, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1116, false));
                        arrayListA0z1111.add(new 2IP(r79, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1112, false));
                        return new 2JV(r512, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r613, (2JR) null, (5tT) null, (String) null, arrayListA0z1111, false);
                    }
                    0sS.A0E("InboxTrayTiledStoryPreviewPog", "getImageUriFromMontageCard returned null, montageCard is null");
                    montageCardA04 = null;
                    long jA0114 = Fv3.A03(f7);
                    int iFzs15 = r87.Fzs(jA0114);
                    long jA0115 = Fv3.A03(f8);
                    int iFzs16 = r87.Fzs(jA0115);
                    if (montageCardA04 == null) {
                        0sS.A0E("InboxTrayTiledStoryPreviewPog", "createStoryPreviewImage imageUri null");
                    }
                    1Rt r11115 = 2QL.A06(r11110);
                    long jA0116 = ANS.A07();
                    1Rt r3112 = 2H1.A09(2H1.A0E(Fv8.A0V(r11115, jA0116), jA0114), jA0115);
                    ArrayList arrayListA0z1117 = 001.A0z();
                    8f2 r11116 = Fv4.A0D(montageCardA04, r4);
                    r11116.A28(A0B);
                    2Qr r11117 = new 2Qr(2Qp.A0i);
                    r11117.A02(migColorScheme.C41());
                    r11117.A0a = true;
                    r11117.A00(migColorScheme.C41());
                    r11117.A0Y = true;
                    r11117.A0O = new 8ve(iFzs15, iFzs16, 2048.0f, 0.6666667f);
                    Fv3.A1M(r11117, AbstractC1601L6u.A04(r87, 12.0f));
                    r11117.A01 = 0;
                    ANS.A1A(r11116, r11117);
                    r11116.A0f(f7);
                    r11116.A0S(f8);
                    ANS.A1B(r11116, arrayListA0z1117);
                    1Rt r3113 = 2H1.A09(2H1.A0E(Fv8.A0V(AbstractC1601L6u.A0X(r11110, new 2IP(r3112, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1117, false), arrayListA0z1112), jA0116), jA0114), jA0115);
                    ArrayList arrayListA0z1118 = 001.A0z();
                    C3373Ls1 c3373Ls8 = new C3373Ls1();
                    c3373Ls8.A05 = migColorScheme;
                    c3373Ls8.A04 = f7;
                    c3373Ls8.A02 = f8;
                    c3373Ls8.A03 = 12.0f;
                    c3373Ls8.A00 = 48.0f;
                    c3373Ls8.A01 = 40.0f;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z1118.add(c3373Ls8);
                    1Rt r615 = Fv8.A0V(AbstractC1601L6u.A0X(r11110, new 2IP(r3113, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1118, false), arrayListA0z1112), 2J6.A07());
                    ArrayList arrayListA0z1119 = 001.A0z();
                    arrayListA0z1119.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, 2sV.A04, 2sZ.A02, r36, 2qm.A09, 2sY.A05, migColorScheme, userKeyA09, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                    1Rt r11118 = AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r11110, new 2IP(r615, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1119, false), arrayListA0z1112), 2J6.A08());
                    ArrayList arrayListA0z11110 = 001.A0z();
                    r7 = this.A06;
                    if (r7 != null) {
                        l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                    } else {
                        l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A08, 2QN.A04, 2QF.A0C, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                    }
                    arrayListA0z11110.add(l86);
                    arrayListA0z1112.add(new 2IP(r11118, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z11110, false));
                    arrayListA0z1111.add(new 2IP(r79, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z1112, false));
                    return new 2JV(r512, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r613, (2JR) null, (5tT) null, (String) null, arrayListA0z1111, false);
                }
                0sS.A0E("InboxTrayTiledStoryPreviewPog", "getUserDisplayName returned null, cannot render component");
                return Fv8.A0a(1Rt.A02, false);
            } catch (Exception e4) {
                0sS.A0N("InboxTrayTiledStoryPreviewPog", e4, "Error rendering InboxTrayTiledStoryPreviewPog component");
                return Fv8.A0a(1Rt.A02, false);
            }
        } catch (Throwable th) {
            r87.A07();
            throw th;
        }
    }
}
