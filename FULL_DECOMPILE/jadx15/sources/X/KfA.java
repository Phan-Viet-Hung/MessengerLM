package X;

import android.content.Context;
import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.closefriendsfeed.fragment.CloseFriendsFeedFragmentNavigation;
import com.facebook.messaging.closefriendsfeed.ui.CloseFriendsFeedCloseFriendsInfoBottomSheetFragment;
import com.facebook.messaging.friending.immersiveprofilev2.repository.ImmersiveProfileV2Repository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photobucket.data.SavedMoment;
import com.facebook.messaging.photobucket.repository.MomentRepositoryImpl;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.ondemand.PushOnDemandControllerManager;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.feature.tee.data.AiClientAction;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KfA extends Vuz implements fum {
    public final int $t = 2;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Object A08;
    public final String A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfA(Context context, UfY ufY, CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation, String str, 5Bx r6, Function0 function0, 5Oq r8) {
        super(2, r6);
        this.A08 = r8;
        this.A07 = closeFriendsFeedFragmentNavigation;
        this.A03 = ufY;
        this.A02 = function0;
        this.A01 = context;
        this.A09 = str;
    }

    public final 5Bx create(Object obj, 5Bx r22) {
        switch (this.$t) {
            case 0:
                5Oq r12 = (5Oq) this.A08;
                CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation = (CloseFriendsFeedFragmentNavigation) this.A07;
                KfA kfA = new KfA((Context) this.A01, (UfY) this.A03, closeFriendsFeedFragmentNavigation, this.A09, r22, (Function0) this.A02, r12);
                kfA.A04 = obj;
                return kfA;
            case TonePalette.NEUTRAL /* 1 */:
                FbUserSession fbUserSession = (FbUserSession) this.A08;
                String str = this.A09;
                Oca oca = (Oca) this.A02;
                KfA kfA2 = new KfA(fbUserSession, (1ck) this.A01, (ImmersiveProfileV2Repository) this.A07, oca, str, r22);
                kfA2.A03 = obj;
                return kfA2;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new KfA((J2C) this.A08, (Hw7) this.A07, this.A09, r22);
            case 3:
                PIw pIw = (PIw) this.A07;
                String str2 = this.A09;
                return new KfA((OHc) this.A01, pIw, (AiClientAction) this.A08, str2, r22);
            case 4:
                InterfaceC0705KoI interfaceC0705KoI = (InterfaceC0705KoI) this.A08;
                PushOnDemandControllerManager pushOnDemandControllerManager = (PushOnDemandControllerManager) this.A07;
                2Fj r3 = (2Fj) this.A02;
                KfA kfA3 = new KfA((InterstitialTrigger) this.A03, (4Gb) this.A04, interfaceC0705KoI, r3, pushOnDemandControllerManager, this.A09, r22, (5zU) this.A01);
                kfA3.A05 = obj;
                return kfA3;
            default:
                Yoq yoq = (Yoq) this.A02;
                Function3 function3 = (Function3) this.A01;
                KfA kfA4 = new KfA((FbUserSession) this.A08, (ThreadKey) this.A05, (HCX) this.A03, this.A09, r22, function3, yoq, (Yoq) this.A04);
                kfA4.A06 = obj;
                return kfA4;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:100:0x0283  */
    /* JADX WARN: Code duplicated, block: B:103:0x0288 A[Catch: Exception -> 0x02c7, CancellationException -> 0x02f1, all -> 0x02f3, TryCatch #10 {CancellationException -> 0x02f1, Exception -> 0x02c7, blocks: (B:35:0x00ea, B:36:0x00ed, B:38:0x00f1, B:40:0x00f7, B:45:0x010b, B:47:0x0113, B:61:0x0130, B:63:0x013c, B:64:0x0143, B:66:0x0156, B:69:0x0166, B:72:0x0172, B:76:0x017c, B:94:0x0256, B:96:0x025e, B:79:0x0189, B:81:0x01a6, B:83:0x01ae, B:85:0x01c0, B:86:0x01cb, B:87:0x01e0, B:101:0x0284, B:103:0x0288, B:88:0x01ff, B:90:0x0203, B:91:0x0245, B:93:0x0249, B:99:0x027e, B:110:0x02c6, B:97:0x0265, B:78:0x0184, B:52:0x011e, B:54:0x0124, B:44:0x0100, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:104:0x028c, B:106:0x0294, B:109:0x02c2, B:26:0x00a4), top: B:254:0x0093, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x03ef A[Catch: Exception -> 0x059b, TryCatch #4 {Exception -> 0x059b, blocks: (B:184:0x0532, B:185:0x0536, B:175:0x04e4, B:155:0x041b, B:157:0x0429, B:160:0x043f, B:161:0x045d, B:164:0x046c, B:166:0x0475, B:177:0x04ea, B:179:0x04fd, B:180:0x0503, B:181:0x0524, B:191:0x0590, B:153:0x0411, B:187:0x053c, B:188:0x0541, B:169:0x0481, B:171:0x049d, B:173:0x04c6, B:174:0x04c8, B:144:0x03d1, B:145:0x03d5, B:147:0x03db, B:148:0x03df, B:150:0x03ef, B:133:0x0398, B:135:0x03a0, B:138:0x03b4, B:141:0x03ba), top: B:257:0x037d }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0410 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:157:0x0429 A[Catch: Exception -> 0x059b, TryCatch #4 {Exception -> 0x059b, blocks: (B:184:0x0532, B:185:0x0536, B:175:0x04e4, B:155:0x041b, B:157:0x0429, B:160:0x043f, B:161:0x045d, B:164:0x046c, B:166:0x0475, B:177:0x04ea, B:179:0x04fd, B:180:0x0503, B:181:0x0524, B:191:0x0590, B:153:0x0411, B:187:0x053c, B:188:0x0541, B:169:0x0481, B:171:0x049d, B:173:0x04c6, B:174:0x04c8, B:144:0x03d1, B:145:0x03d5, B:147:0x03db, B:148:0x03df, B:150:0x03ef, B:133:0x0398, B:135:0x03a0, B:138:0x03b4, B:141:0x03ba), top: B:257:0x037d }] */
    /* JADX WARN: Code duplicated, block: B:159:0x043c  */
    /* JADX WARN: Code duplicated, block: B:163:0x046a  */
    /* JADX WARN: Code duplicated, block: B:173:0x04c6 A[Catch: Exception -> 0x059b, TryCatch #4 {Exception -> 0x059b, blocks: (B:184:0x0532, B:185:0x0536, B:175:0x04e4, B:155:0x041b, B:157:0x0429, B:160:0x043f, B:161:0x045d, B:164:0x046c, B:166:0x0475, B:177:0x04ea, B:179:0x04fd, B:180:0x0503, B:181:0x0524, B:191:0x0590, B:153:0x0411, B:187:0x053c, B:188:0x0541, B:169:0x0481, B:171:0x049d, B:173:0x04c6, B:174:0x04c8, B:144:0x03d1, B:145:0x03d5, B:147:0x03db, B:148:0x03df, B:150:0x03ef, B:133:0x0398, B:135:0x03a0, B:138:0x03b4, B:141:0x03ba), top: B:257:0x037d }] */
    /* JADX WARN: Code duplicated, block: B:177:0x04ea A[Catch: Exception -> 0x059b, TryCatch #4 {Exception -> 0x059b, blocks: (B:184:0x0532, B:185:0x0536, B:175:0x04e4, B:155:0x041b, B:157:0x0429, B:160:0x043f, B:161:0x045d, B:164:0x046c, B:166:0x0475, B:177:0x04ea, B:179:0x04fd, B:180:0x0503, B:181:0x0524, B:191:0x0590, B:153:0x0411, B:187:0x053c, B:188:0x0541, B:169:0x0481, B:171:0x049d, B:173:0x04c6, B:174:0x04c8, B:144:0x03d1, B:145:0x03d5, B:147:0x03db, B:148:0x03df, B:150:0x03ef, B:133:0x0398, B:135:0x03a0, B:138:0x03b4, B:141:0x03ba), top: B:257:0x037d }] */
    /* JADX WARN: Code duplicated, block: B:179:0x04fd A[Catch: Exception -> 0x059b, TryCatch #4 {Exception -> 0x059b, blocks: (B:184:0x0532, B:185:0x0536, B:175:0x04e4, B:155:0x041b, B:157:0x0429, B:160:0x043f, B:161:0x045d, B:164:0x046c, B:166:0x0475, B:177:0x04ea, B:179:0x04fd, B:180:0x0503, B:181:0x0524, B:191:0x0590, B:153:0x0411, B:187:0x053c, B:188:0x0541, B:169:0x0481, B:171:0x049d, B:173:0x04c6, B:174:0x04c8, B:144:0x03d1, B:145:0x03d5, B:147:0x03db, B:148:0x03df, B:150:0x03ef, B:133:0x0398, B:135:0x03a0, B:138:0x03b4, B:141:0x03ba), top: B:257:0x037d }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0531  */
    /* JADX WARN: Code duplicated, block: B:187:0x053c A[Catch: Exception -> 0x059b, TryCatch #4 {Exception -> 0x059b, blocks: (B:184:0x0532, B:185:0x0536, B:175:0x04e4, B:155:0x041b, B:157:0x0429, B:160:0x043f, B:161:0x045d, B:164:0x046c, B:166:0x0475, B:177:0x04ea, B:179:0x04fd, B:180:0x0503, B:181:0x0524, B:191:0x0590, B:153:0x0411, B:187:0x053c, B:188:0x0541, B:169:0x0481, B:171:0x049d, B:173:0x04c6, B:174:0x04c8, B:144:0x03d1, B:145:0x03d5, B:147:0x03db, B:148:0x03df, B:150:0x03ef, B:133:0x0398, B:135:0x03a0, B:138:0x03b4, B:141:0x03ba), top: B:257:0x037d }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0100 A[Catch: Exception -> 0x02c7, CancellationException -> 0x02f1, all -> 0x02f3, TryCatch #10 {CancellationException -> 0x02f1, Exception -> 0x02c7, blocks: (B:35:0x00ea, B:36:0x00ed, B:38:0x00f1, B:40:0x00f7, B:45:0x010b, B:47:0x0113, B:61:0x0130, B:63:0x013c, B:64:0x0143, B:66:0x0156, B:69:0x0166, B:72:0x0172, B:76:0x017c, B:94:0x0256, B:96:0x025e, B:79:0x0189, B:81:0x01a6, B:83:0x01ae, B:85:0x01c0, B:86:0x01cb, B:87:0x01e0, B:101:0x0284, B:103:0x0288, B:88:0x01ff, B:90:0x0203, B:91:0x0245, B:93:0x0249, B:99:0x027e, B:110:0x02c6, B:97:0x0265, B:78:0x0184, B:52:0x011e, B:54:0x0124, B:44:0x0100, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:104:0x028c, B:106:0x0294, B:109:0x02c2, B:26:0x00a4), top: B:254:0x0093, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0113 A[Catch: Exception -> 0x02c7, CancellationException -> 0x02f1, all -> 0x02f3, TryCatch #10 {CancellationException -> 0x02f1, Exception -> 0x02c7, blocks: (B:35:0x00ea, B:36:0x00ed, B:38:0x00f1, B:40:0x00f7, B:45:0x010b, B:47:0x0113, B:61:0x0130, B:63:0x013c, B:64:0x0143, B:66:0x0156, B:69:0x0166, B:72:0x0172, B:76:0x017c, B:94:0x0256, B:96:0x025e, B:79:0x0189, B:81:0x01a6, B:83:0x01ae, B:85:0x01c0, B:86:0x01cb, B:87:0x01e0, B:101:0x0284, B:103:0x0288, B:88:0x01ff, B:90:0x0203, B:91:0x0245, B:93:0x0249, B:99:0x027e, B:110:0x02c6, B:97:0x0265, B:78:0x0184, B:52:0x011e, B:54:0x0124, B:44:0x0100, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:104:0x028c, B:106:0x0294, B:109:0x02c2, B:26:0x00a4), top: B:254:0x0093, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0119  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:52:0x011e A[Catch: Exception -> 0x02c7, CancellationException -> 0x02f1, all -> 0x02f3, TryCatch #10 {CancellationException -> 0x02f1, Exception -> 0x02c7, blocks: (B:35:0x00ea, B:36:0x00ed, B:38:0x00f1, B:40:0x00f7, B:45:0x010b, B:47:0x0113, B:61:0x0130, B:63:0x013c, B:64:0x0143, B:66:0x0156, B:69:0x0166, B:72:0x0172, B:76:0x017c, B:94:0x0256, B:96:0x025e, B:79:0x0189, B:81:0x01a6, B:83:0x01ae, B:85:0x01c0, B:86:0x01cb, B:87:0x01e0, B:101:0x0284, B:103:0x0288, B:88:0x01ff, B:90:0x0203, B:91:0x0245, B:93:0x0249, B:99:0x027e, B:110:0x02c6, B:97:0x0265, B:78:0x0184, B:52:0x011e, B:54:0x0124, B:44:0x0100, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:104:0x028c, B:106:0x0294, B:109:0x02c2, B:26:0x00a4), top: B:254:0x0093, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:60:0x012f A[PHI: r2
      0x012f: PHI (r2v39 java.lang.String) = (r2v31 java.lang.String), (r2v40 java.lang.String) binds: [B:59:0x012d, B:50:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x013c A[Catch: Exception -> 0x02c7, CancellationException -> 0x02f1, all -> 0x02f3, TryCatch #10 {CancellationException -> 0x02f1, Exception -> 0x02c7, blocks: (B:35:0x00ea, B:36:0x00ed, B:38:0x00f1, B:40:0x00f7, B:45:0x010b, B:47:0x0113, B:61:0x0130, B:63:0x013c, B:64:0x0143, B:66:0x0156, B:69:0x0166, B:72:0x0172, B:76:0x017c, B:94:0x0256, B:96:0x025e, B:79:0x0189, B:81:0x01a6, B:83:0x01ae, B:85:0x01c0, B:86:0x01cb, B:87:0x01e0, B:101:0x0284, B:103:0x0288, B:88:0x01ff, B:90:0x0203, B:91:0x0245, B:93:0x0249, B:99:0x027e, B:110:0x02c6, B:97:0x0265, B:78:0x0184, B:52:0x011e, B:54:0x0124, B:44:0x0100, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:104:0x028c, B:106:0x0294, B:109:0x02c2, B:26:0x00a4), top: B:254:0x0093, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0143 A[Catch: Exception -> 0x02c7, CancellationException -> 0x02f1, all -> 0x02f3, TryCatch #10 {CancellationException -> 0x02f1, Exception -> 0x02c7, blocks: (B:35:0x00ea, B:36:0x00ed, B:38:0x00f1, B:40:0x00f7, B:45:0x010b, B:47:0x0113, B:61:0x0130, B:63:0x013c, B:64:0x0143, B:66:0x0156, B:69:0x0166, B:72:0x0172, B:76:0x017c, B:94:0x0256, B:96:0x025e, B:79:0x0189, B:81:0x01a6, B:83:0x01ae, B:85:0x01c0, B:86:0x01cb, B:87:0x01e0, B:101:0x0284, B:103:0x0288, B:88:0x01ff, B:90:0x0203, B:91:0x0245, B:93:0x0249, B:99:0x027e, B:110:0x02c6, B:97:0x0265, B:78:0x0184, B:52:0x011e, B:54:0x0124, B:44:0x0100, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:104:0x028c, B:106:0x0294, B:109:0x02c2, B:26:0x00a4), top: B:254:0x0093, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0172 A[Catch: Exception -> 0x02c7, CancellationException -> 0x02f1, all -> 0x02f3, TryCatch #10 {CancellationException -> 0x02f1, Exception -> 0x02c7, blocks: (B:35:0x00ea, B:36:0x00ed, B:38:0x00f1, B:40:0x00f7, B:45:0x010b, B:47:0x0113, B:61:0x0130, B:63:0x013c, B:64:0x0143, B:66:0x0156, B:69:0x0166, B:72:0x0172, B:76:0x017c, B:94:0x0256, B:96:0x025e, B:79:0x0189, B:81:0x01a6, B:83:0x01ae, B:85:0x01c0, B:86:0x01cb, B:87:0x01e0, B:101:0x0284, B:103:0x0288, B:88:0x01ff, B:90:0x0203, B:91:0x0245, B:93:0x0249, B:99:0x027e, B:110:0x02c6, B:97:0x0265, B:78:0x0184, B:52:0x011e, B:54:0x0124, B:44:0x0100, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:104:0x028c, B:106:0x0294, B:109:0x02c2, B:26:0x00a4), top: B:254:0x0093, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0177  */
    /* JADX WARN: Code duplicated, block: B:78:0x0184 A[Catch: Exception -> 0x02c7, CancellationException -> 0x02f1, all -> 0x02f3, TryCatch #10 {CancellationException -> 0x02f1, Exception -> 0x02c7, blocks: (B:35:0x00ea, B:36:0x00ed, B:38:0x00f1, B:40:0x00f7, B:45:0x010b, B:47:0x0113, B:61:0x0130, B:63:0x013c, B:64:0x0143, B:66:0x0156, B:69:0x0166, B:72:0x0172, B:76:0x017c, B:94:0x0256, B:96:0x025e, B:79:0x0189, B:81:0x01a6, B:83:0x01ae, B:85:0x01c0, B:86:0x01cb, B:87:0x01e0, B:101:0x0284, B:103:0x0288, B:88:0x01ff, B:90:0x0203, B:91:0x0245, B:93:0x0249, B:99:0x027e, B:110:0x02c6, B:97:0x0265, B:78:0x0184, B:52:0x011e, B:54:0x0124, B:44:0x0100, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:104:0x028c, B:106:0x0294, B:109:0x02c2, B:26:0x00a4), top: B:254:0x0093, outer: #2 }] */
    public final Object invokeSuspend(Object obj) throws 0Up {
        QuickPromotionDefinition quickPromotionDefinitionA1C;
        5xu r3;
        PIw pIw;
        String str;
        Object obj2;
        OHc oHc;
        QJa qJa;
        Object value;
        Iqm iqm;
        J25 j25;
        Object objA06;
        Hw7 hw7;
        String str2;
        J2C j2c;
        String str3;
        Object objA08;
        Hw7 hw8;
        J2C j2c2;
        Throwable thA00;
        String message;
        Yoq yoq;
        Object value2;
        Iqm iqm2;
        String message2;
        J25 j26;
        SavedMoment savedMoment;
        Yoq yoq2;
        Object value3;
        Iqm iqm3;
        String str4;
        J2D j2d;
        J26 j27;
        Throwable thA01;
        String message3;
        Yoq yoq3;
        Object value4;
        Iqm iqm4;
        String message4;
        J25 j28;
        5Oq r7;
        Unit unit;
        C2419Lbg c2419Lbg;
        User user;
        String string;
        String strA0v;
        String str5;
        CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation;
        FbUserSession fbUserSession;
        boolean z;
        String str6;
        Object m1k;
        CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation2;
        0YG r12;
        boolean z2;
        String str7;
        String str8;
        String str9;
        String strA00;
        Object objA00 = obj;
        switch (this.$t) {
            case 0:
                5zU r8 = (5zU) this.A04;
                1HI r1 = 1HI.A02;
                int i = this.A00;
                String strA05 = null;
                try {
                    try {
                        if (i != 0) {
                            if (i != 1) {
                                c2419Lbg = (C2419Lbg) this.A06;
                                04M.A01(objA00);
                            } else {
                                r7 = (5Oq) this.A05;
                                04M.A01(objA00);
                            }
                            user = (User) objA00;
                            if (user != null || (string = user.A0b.firstName) == null) {
                                string = ((Context) this.A01).getString(2132020785);
                            } else {
                                if (QJX.A19(string)) {
                                    string = null;
                                }
                                if (string == null) {
                                    string = ((Context) this.A01).getString(2132020785);
                                }
                            }
                            strA0v = ((UfY) this.A03).A03;
                            if (strA0v == null) {
                                if (user != null || (strA0v = HqA.A0v(user)) == null || QJX.A19(strA0v)) {
                                    strA0v = null;
                                }
                                str5 = string;
                                if (strA0v != null) {
                                    str5 = strA0v;
                                }
                            } else {
                                if (QJX.A19(strA0v)) {
                                    strA0v = null;
                                }
                                if (strA0v == null) {
                                    if (user != null) {
                                        strA0v = null;
                                    } else {
                                        strA0v = null;
                                    }
                                    str5 = string;
                                    if (strA0v != null) {
                                        str5 = strA0v;
                                    }
                                } else {
                                    str5 = strA0v;
                                }
                            }
                            closeFriendsFeedFragmentNavigation = (CloseFriendsFeedFragmentNavigation) this.A07;
                            if (closeFriendsFeedFragmentNavigation.A0O.isAdded()) {
                                CloseFriendsFeedFragmentNavigation.A0C(closeFriendsFeedFragmentNavigation);
                                unit = Unit.INSTANCE;
                                ((CloseFriendsFeedFragmentNavigation) this.A07).A0f = false;
                                return unit;
                            }
                            CloseFriendsFeedFragmentNavigation.A03(closeFriendsFeedFragmentNavigation);
                            fbUserSession = ((CloseFriendsFeedFragmentNavigation) this.A07).A01;
                            z = false;
                            csz.A0q(fbUserSession, 0);
                            if (1pQ.A02(fbUserSession) && 18k.A1Y(1B2.A06(), 72344231566065295L)) {
                                z = true;
                            }
                            String str10 = this.A09;
                            str6 = ((UfY) this.A03).A04;
                            if (str6 == null) {
                                strA05 = str6;
                            } else if (user != null) {
                                strA05 = user.A05();
                            }
                            if (c2419Lbg != null || (z && c2419Lbg.A03.isEmpty())) {
                                m1k = new M1K(str5, string, strA05);
                            } else if (c2419Lbg.A03.contains(str10)) {
                                m1k = new M1J(str5, string, strA05);
                            } else {
                                m1k = new M1L(str5, string, strA05, c2419Lbg.A01, c2419Lbg.A02, c2419Lbg.A00);
                            }
                            closeFriendsFeedFragmentNavigation2 = (CloseFriendsFeedFragmentNavigation) this.A07;
                            U6q u6q = ((UfY) this.A03).A01;
                            Function0 function0 = (Function0) this.A02;
                            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                            r12 = 18l.A0E(closeFriendsFeedFragmentNavigation2.A0O);
                            csz.A0q(str10, 2);
                            if (r12.A0B && r12.A0a("CloseFriendsFeedCloseFriendsInfoBottomSheetFragment") == null) {
                                CloseFriendsFeedCloseFriendsInfoBottomSheetFragment closeFriendsFeedCloseFriendsInfoBottomSheetFragment = new CloseFriendsFeedCloseFriendsInfoBottomSheetFragment();
                                closeFriendsFeedCloseFriendsInfoBottomSheetFragment.A01 = function0;
                                Bundle bundleA06 = 001.A06();
                                if (m1k instanceof M1K) {
                                    bundleA06.putInt("state_type", 0);
                                    M1K m1k2 = (M1K) m1k;
                                    str7 = m1k2.A01;
                                    str8 = m1k2.A00;
                                    str9 = m1k2.A02;
                                } else {
                                    if (m1k instanceof M1L) {
                                        bundleA06.putInt("state_type", 1);
                                        M1L m1l = (M1L) m1k;
                                        String str11 = m1l.A04;
                                        String str12 = m1l.A03;
                                        String str13 = m1l.A05;
                                        bundleA06.putString(AbstractC1599L6s.A00(47), str11);
                                        bundleA06.putString("creator_first_name", str12);
                                        bundleA06.putString(AbstractC1599L6s.A00(193), str13);
                                        bundleA06.putString(AbstractC1599L6s.A00(424), m1l.A01);
                                        bundleA06.putString(AbstractC1599L6s.A00(425), m1l.A02);
                                        strA00 = AbstractC1599L6s.A00(423);
                                        str9 = m1l.A00;
                                    } else {
                                        if (!(m1k instanceof M1J)) {
                                            throw 18k.A1A();
                                        }
                                        bundleA06.putInt("state_type", 2);
                                        M1J m1j = (M1J) m1k;
                                        str7 = m1j.A01;
                                        str8 = m1j.A00;
                                        str9 = m1j.A02;
                                    }
                                    bundleA06.putString(strA00, str9);
                                    bundleA06.putString("author_id", str10);
                                    Fv4.A0z(bundleA06, u6q, "content_type");
                                    bundleA06.putBoolean(AbstractC1599L6s.A00(531), z);
                                    closeFriendsFeedCloseFriendsInfoBottomSheetFragment.setArguments(bundleA06);
                                    closeFriendsFeedCloseFriendsInfoBottomSheetFragment.A1L(r12, "CloseFriendsFeedCloseFriendsInfoBottomSheetFragment");
                                    z2 = true;
                                }
                                bundleA06.putString(AbstractC1599L6s.A00(47), str7);
                                bundleA06.putString("creator_first_name", str8);
                                strA00 = AbstractC1599L6s.A00(193);
                                bundleA06.putString(strA00, str9);
                                bundleA06.putString("author_id", str10);
                                Fv4.A0z(bundleA06, u6q, "content_type");
                                bundleA06.putBoolean(AbstractC1599L6s.A00(531), z);
                                closeFriendsFeedCloseFriendsInfoBottomSheetFragment.setArguments(bundleA06);
                                closeFriendsFeedCloseFriendsInfoBottomSheetFragment.A1L(r12, "CloseFriendsFeedCloseFriendsInfoBottomSheetFragment");
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            closeFriendsFeedFragmentNavigation2.A0e = z2;
                            if (!z2) {
                                CloseFriendsFeedFragmentNavigation.A0C(closeFriendsFeedFragmentNavigation2);
                            }
                            ((CloseFriendsFeedFragmentNavigation) this.A07).A0f = false;
                            break;
                        } else {
                            04M.A01(objA00);
                            r7 = 1G9.A02(1Eu.A00, new VYV((CloseFriendsFeedFragmentNavigation) this.A07, this.A09, (5Bx) null, 0), r8);
                            5Oq r2 = (5Oq) this.A08;
                            this.A04 = null;
                            this.A05 = r7;
                            this.A00 = 1;
                            objA00 = r2.AQi(this);
                            if (objA00 == r1) {
                                return r1;
                            }
                        }
                        MIH mih = (MIH) objA00;
                        if (mih instanceof C3829LzR) {
                            C3829LzR c3829LzR = (C3829LzR) mih;
                            ((CloseFriendsFeedFragmentNavigation) this.A07).A0R = c3829LzR.A01;
                            c2419Lbg = c3829LzR.A00;
                            this.A04 = null;
                            this.A05 = null;
                            this.A06 = c2419Lbg;
                            this.A00 = 2;
                            objA00 = r7.AQi(this);
                            if (objA00 == r1) {
                                return r1;
                            }
                            user = (User) objA00;
                            if (user != null) {
                                string = ((Context) this.A01).getString(2132020785);
                            } else {
                                string = ((Context) this.A01).getString(2132020785);
                            }
                            strA0v = ((UfY) this.A03).A03;
                            if (strA0v == null) {
                                if (user != null) {
                                    strA0v = null;
                                } else {
                                    strA0v = null;
                                }
                                str5 = string;
                                if (strA0v != null) {
                                    str5 = strA0v;
                                }
                            } else {
                                if (QJX.A19(strA0v)) {
                                    strA0v = null;
                                }
                                if (strA0v == null) {
                                    if (user != null) {
                                        strA0v = null;
                                    } else {
                                        strA0v = null;
                                    }
                                    str5 = string;
                                    if (strA0v != null) {
                                        str5 = strA0v;
                                    }
                                } else {
                                    str5 = strA0v;
                                }
                            }
                            closeFriendsFeedFragmentNavigation = (CloseFriendsFeedFragmentNavigation) this.A07;
                            if (closeFriendsFeedFragmentNavigation.A0O.isAdded()) {
                                CloseFriendsFeedFragmentNavigation.A03(closeFriendsFeedFragmentNavigation);
                                fbUserSession = ((CloseFriendsFeedFragmentNavigation) this.A07).A01;
                                z = false;
                                csz.A0q(fbUserSession, 0);
                                if (1pQ.A02(fbUserSession)) {
                                    z = true;
                                }
                                String str14 = this.A09;
                                str6 = ((UfY) this.A03).A04;
                                if (str6 == null) {
                                    strA05 = str6;
                                } else if (user != null) {
                                    strA05 = user.A05();
                                }
                                if (c2419Lbg != null) {
                                    m1k = new M1K(str5, string, strA05);
                                } else {
                                    m1k = new M1K(str5, string, strA05);
                                }
                                closeFriendsFeedFragmentNavigation2 = (CloseFriendsFeedFragmentNavigation) this.A07;
                                U6q u6q2 = ((UfY) this.A03).A01;
                                Function0 function1 = (Function0) this.A02;
                                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                                r12 = 18l.A0E(closeFriendsFeedFragmentNavigation2.A0O);
                                csz.A0q(str14, 2);
                                if (r12.A0B) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                closeFriendsFeedFragmentNavigation2.A0e = z2;
                                if (!z2) {
                                    CloseFriendsFeedFragmentNavigation.A0C(closeFriendsFeedFragmentNavigation2);
                                }
                                ((CloseFriendsFeedFragmentNavigation) this.A07).A0f = false;
                            } else {
                                CloseFriendsFeedFragmentNavigation.A0C(closeFriendsFeedFragmentNavigation);
                                unit = Unit.INSTANCE;
                            }
                            break;
                        } else {
                            if (!csz.areEqual(mih, C3830LzS.A00)) {
                                throw 18k.A1A();
                            }
                            ((CloseFriendsFeedFragmentNavigation) this.A07).A0R = false;
                            r7.AUe((CancellationException) null);
                            CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation3 = (CloseFriendsFeedFragmentNavigation) this.A07;
                            closeFriendsFeedFragmentNavigation3.A0c = null;
                            CloseFriendsFeedFragmentNavigation.A0A((UfY) this.A03, closeFriendsFeedFragmentNavigation3, new NcP(closeFriendsFeedFragmentNavigation3, 103), (Function0) this.A02);
                            unit = Unit.INSTANCE;
                        }
                        ((CloseFriendsFeedFragmentNavigation) this.A07).A0f = false;
                        return unit;
                    } catch (Throwable th) {
                        ((CloseFriendsFeedFragmentNavigation) this.A07).A0f = false;
                        throw th;
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    0sS.A0O(AbstractC1599L6s.A00(162), e2, "Failed to open Close Friends info sheet");
                    CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation4 = (CloseFriendsFeedFragmentNavigation) this.A07;
                    CloseFriendsFeedFragmentNavigation.A0A((UfY) this.A03, closeFriendsFeedFragmentNavigation4, new NcP(closeFriendsFeedFragmentNavigation4, 102), (Function0) this.A02);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Sen sen = (Sen) this.A03;
                1HI r4 = 1HI.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    04M.A01(objA00);
                    InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A08;
                    PLB plb = (PLB) 1DJ.A06(interfaceC6707NSb, 148842);
                    OjK ojKA05 = plb.A05((Oca) this.A02, this.A09);
                    1xf r13 = new 1xf();
                    r13.element = true;
                    fvE fve = new fvE(new Q0Y((ImmersiveProfileV2Repository) this.A07, ojKA05, plb, (5Bx) null), new 6Ca(new Nh4(ojKA05, r13, plb, (5Bx) null, 5), 2Cx.A00(new Q0S(interfaceC6707NSb, this.A01, this.A07, (5Bx) null, 2)), 4), 77);
                    this.A03 = null;
                    this.A04 = null;
                    this.A05 = null;
                    this.A06 = null;
                    this.A00 = 1;
                    if (1wa.A02(this, fve, sen) == r4) {
                        return r4;
                    }
                } else {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r5 = 1HI.A02;
                int i3 = this.A00;
                try {
                    if (i3 != 0) {
                        if (i3 != 1) {
                            str3 = (String) this.A06;
                            j2c = (J2C) this.A05;
                            str2 = (String) this.A04;
                            hw7 = (Hw7) this.A03;
                            objA06 = this.A02;
                            objA08 = Dhh.A0e(objA00);
                        } else {
                            objA06 = Dhh.A0e(objA00);
                        }
                        if (!(objA08 instanceof 04K)) {
                            savedMoment = (SavedMoment) objA08;
                            yoq2 = hw7.A0B;
                            do {
                                value3 = yoq2.getValue();
                                iqm3 = (Iqm) value3;
                                str4 = savedMoment.A03;
                                j2d = new J2D(savedMoment.A00, str4, savedMoment.A04, savedMoment.A05, savedMoment.A06, (String) null, savedMoment.A01, savedMoment.A09, iqm3.A00, savedMoment.A0B, savedMoment.A0C);
                                j27 = new J26();
                                j27.A00 = str4;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq2.AYl(value3, Iqm.A01(j27, (JHp) null, j2d, iqm3, (String) null, 0, 1790, false, false, false)));
                            RqG.A01(HqC.A0h(hw7.A05), 475532050, hw7.A00);
                            HqC.A0g(hw7.A04).A0A(Hw7.A00(j2c, hw7, str4), (Long) null, hw7.A01, true);
                            String str15 = j2c.A01;
                            if (!hw7.A0D) {
                                str3 = j2c.A04;
                            }
                            Jel.A00.G16(new Is1(savedMoment, str2, str15, str3, j2c.A02, j2c.A06));
                        }
                        thA01 = 04J.A00(objA08);
                        if (thA01 != null) {
                            0sS.A0H("MomentViewerVM", "Failed to save moment", thA01);
                            RqG rqGA0h = HqC.A0h(hw7.A05);
                            int i4 = hw7.A00;
                            message3 = thA01.getMessage();
                            if (message3 == null) {
                                message3 = css.A00(82);
                            }
                            RqG.A03(rqGA0h, message3, 475532050, i4);
                            HqC.A0g(hw7.A04).A0A(Hw7.A00(j2c, hw7, (String) null), 7Br.A0w(10L), hw7.A01, false);
                            yoq3 = hw7.A0B;
                            do {
                                value4 = yoq3.getValue();
                                iqm4 = (Iqm) value4;
                                message4 = thA01.getMessage();
                                if (message4 == null) {
                                    message4 = "Failed to save moment";
                                }
                                j28 = new J25();
                                j28.A00 = message4;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq3.AYl(value4, Iqm.A02(j28, iqm4)));
                        }
                        hw8 = (Hw7) this.A07;
                        j2c2 = (J2C) this.A08;
                        thA00 = 04J.A00(objA06);
                        if (thA00 != null) {
                            0sS.A0H("MomentViewerVM", "Failed to create collection", thA00);
                            RqG rqGA0h2 = HqC.A0h(hw8.A05);
                            int i5 = hw8.A00;
                            message = thA00.getMessage();
                            if (message == null) {
                                message = "collection_failed";
                            }
                            RqG.A03(rqGA0h2, message, 475532050, i5);
                            HqC.A0g(hw8.A04).A0A(Hw7.A00(j2c2, hw8, (String) null), 7Br.A0w(10L), hw8.A01, false);
                            yoq = hw8.A0B;
                            do {
                                value2 = yoq.getValue();
                                iqm2 = (Iqm) value2;
                                message2 = thA00.getMessage();
                                if (message2 == null) {
                                    message2 = "Failed to create collection";
                                }
                                j26 = new J25();
                                j26.A00 = message2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq.AYl(value2, Iqm.A02(j26, iqm2)));
                        }
                    } else {
                        04M.A01(objA00);
                        J2C j2c3 = (J2C) this.A08;
                        objA06 = j2c3.A04;
                        if (objA06 == null) {
                            MomentRepositoryImpl momentRepositoryImpl = (MomentRepositoryImpl) 19I.A0F(((Hw7) this.A07).A03);
                            String str16 = this.A09;
                            String str17 = j2c3.A01;
                            if (str17 == null) {
                                str17 = "Other";
                            }
                            String str18 = j2c3.A03;
                            if (str18 == null) {
                                str18 = "";
                            }
                            List list = j2c3.A06;
                            this.A00 = 1;
                            objA06 = momentRepositoryImpl.A06(str16, str17, str18, (String) null, list, this);
                            if (objA06 == r5) {
                                return r5;
                            }
                        } else {
                            hw7 = (Hw7) this.A07;
                            str2 = this.A09;
                            j2c = (J2C) this.A08;
                            if (!(objA06 instanceof 04K)) {
                                str3 = (String) objA06;
                                MomentRepositoryImpl momentRepositoryImpl2 = (MomentRepositoryImpl) 19I.A0F(hw7.A03);
                                String str19 = j2c.A04;
                                this.A01 = null;
                                this.A02 = objA06;
                                this.A03 = hw7;
                                this.A04 = str2;
                                this.A05 = j2c;
                                this.A06 = str3;
                                this.A00 = 2;
                                objA08 = momentRepositoryImpl2.A08(str3, str2, str19, this);
                                if (objA08 == r5) {
                                    return r5;
                                }
                                if (!(objA08 instanceof 04K)) {
                                    savedMoment = (SavedMoment) objA08;
                                    yoq2 = hw7.A0B;
                                    do {
                                        value3 = yoq2.getValue();
                                        iqm3 = (Iqm) value3;
                                        str4 = savedMoment.A03;
                                        j2d = new J2D(savedMoment.A00, str4, savedMoment.A04, savedMoment.A05, savedMoment.A06, (String) null, savedMoment.A01, savedMoment.A09, iqm3.A00, savedMoment.A0B, savedMoment.A0C);
                                        j27 = new J26();
                                        j27.A00 = str4;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } while (!yoq2.AYl(value3, Iqm.A01(j27, (JHp) null, j2d, iqm3, (String) null, 0, 1790, false, false, false)));
                                    RqG.A01(HqC.A0h(hw7.A05), 475532050, hw7.A00);
                                    HqC.A0g(hw7.A04).A0A(Hw7.A00(j2c, hw7, str4), (Long) null, hw7.A01, true);
                                    String str110 = j2c.A01;
                                    if (!hw7.A0D) {
                                        str3 = j2c.A04;
                                    }
                                    Jel.A00.G16(new Is1(savedMoment, str2, str110, str3, j2c.A02, j2c.A06));
                                }
                                thA01 = 04J.A00(objA08);
                                if (thA01 != null) {
                                    0sS.A0H("MomentViewerVM", "Failed to save moment", thA01);
                                    RqG rqGA0h3 = HqC.A0h(hw7.A05);
                                    int i6 = hw7.A00;
                                    message3 = thA01.getMessage();
                                    if (message3 == null) {
                                        message3 = css.A00(82);
                                    }
                                    RqG.A03(rqGA0h3, message3, 475532050, i6);
                                    HqC.A0g(hw7.A04).A0A(Hw7.A00(j2c, hw7, (String) null), 7Br.A0w(10L), hw7.A01, false);
                                    yoq3 = hw7.A0B;
                                    do {
                                        value4 = yoq3.getValue();
                                        iqm4 = (Iqm) value4;
                                        message4 = thA01.getMessage();
                                        if (message4 == null) {
                                            message4 = "Failed to save moment";
                                        }
                                        j28 = new J25();
                                        j28.A00 = message4;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } while (!yoq3.AYl(value4, Iqm.A02(j28, iqm4)));
                                }
                            }
                        }
                        hw8 = (Hw7) this.A07;
                        j2c2 = (J2C) this.A08;
                        thA00 = 04J.A00(objA06);
                        if (thA00 != null) {
                            0sS.A0H("MomentViewerVM", "Failed to create collection", thA00);
                            RqG rqGA0h4 = HqC.A0h(hw8.A05);
                            int i7 = hw8.A00;
                            message = thA00.getMessage();
                            if (message == null) {
                                message = "collection_failed";
                            }
                            RqG.A03(rqGA0h4, message, 475532050, i7);
                            HqC.A0g(hw8.A04).A0A(Hw7.A00(j2c2, hw8, (String) null), 7Br.A0w(10L), hw8.A01, false);
                            yoq = hw8.A0B;
                            do {
                                value2 = yoq.getValue();
                                iqm2 = (Iqm) value2;
                                message2 = thA00.getMessage();
                                if (message2 == null) {
                                    message2 = "Failed to create collection";
                                }
                                j26 = new J25();
                                j26.A00 = message2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq.AYl(value2, Iqm.A02(j26, iqm2)));
                        }
                    }
                    if (!(objA06 instanceof 04K)) {
                        objA06 = ((SavedMoment) objA06).A03;
                    }
                    hw7 = (Hw7) this.A07;
                    str2 = this.A09;
                    j2c = (J2C) this.A08;
                    if (!(objA06 instanceof 04K)) {
                        str3 = (String) objA06;
                        MomentRepositoryImpl momentRepositoryImpl3 = (MomentRepositoryImpl) 19I.A0F(hw7.A03);
                        String str111 = j2c.A04;
                        this.A01 = null;
                        this.A02 = objA06;
                        this.A03 = hw7;
                        this.A04 = str2;
                        this.A05 = j2c;
                        this.A06 = str3;
                        this.A00 = 2;
                        objA08 = momentRepositoryImpl3.A08(str3, str2, str111, this);
                        if (objA08 == r5) {
                            return r5;
                        }
                        if (!(objA08 instanceof 04K)) {
                            savedMoment = (SavedMoment) objA08;
                            yoq2 = hw7.A0B;
                            do {
                                value3 = yoq2.getValue();
                                iqm3 = (Iqm) value3;
                                str4 = savedMoment.A03;
                                j2d = new J2D(savedMoment.A00, str4, savedMoment.A04, savedMoment.A05, savedMoment.A06, (String) null, savedMoment.A01, savedMoment.A09, iqm3.A00, savedMoment.A0B, savedMoment.A0C);
                                j27 = new J26();
                                j27.A00 = str4;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq2.AYl(value3, Iqm.A01(j27, (JHp) null, j2d, iqm3, (String) null, 0, 1790, false, false, false)));
                            RqG.A01(HqC.A0h(hw7.A05), 475532050, hw7.A00);
                            HqC.A0g(hw7.A04).A0A(Hw7.A00(j2c, hw7, str4), (Long) null, hw7.A01, true);
                            String str112 = j2c.A01;
                            if (!hw7.A0D) {
                                str3 = j2c.A04;
                            }
                            Jel.A00.G16(new Is1(savedMoment, str2, str112, str3, j2c.A02, j2c.A06));
                        }
                        thA01 = 04J.A00(objA08);
                        if (thA01 != null) {
                            0sS.A0H("MomentViewerVM", "Failed to save moment", thA01);
                            RqG rqGA0h5 = HqC.A0h(hw7.A05);
                            int i8 = hw7.A00;
                            message3 = thA01.getMessage();
                            if (message3 == null) {
                                message3 = css.A00(82);
                            }
                            RqG.A03(rqGA0h5, message3, 475532050, i8);
                            HqC.A0g(hw7.A04).A0A(Hw7.A00(j2c, hw7, (String) null), 7Br.A0w(10L), hw7.A01, false);
                            yoq3 = hw7.A0B;
                            do {
                                value4 = yoq3.getValue();
                                iqm4 = (Iqm) value4;
                                message4 = thA01.getMessage();
                                if (message4 == null) {
                                    message4 = "Failed to save moment";
                                }
                                j28 = new J25();
                                j28.A00 = message4;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq3.AYl(value4, Iqm.A02(j28, iqm4)));
                        }
                        hw8 = (Hw7) this.A07;
                        j2c2 = (J2C) this.A08;
                        thA00 = 04J.A00(objA06);
                        if (thA00 != null) {
                            0sS.A0H("MomentViewerVM", "Failed to create collection", thA00);
                            RqG rqGA0h6 = HqC.A0h(hw8.A05);
                            int i9 = hw8.A00;
                            message = thA00.getMessage();
                            if (message == null) {
                                message = "collection_failed";
                            }
                            RqG.A03(rqGA0h6, message, 475532050, i9);
                            HqC.A0g(hw8.A04).A0A(Hw7.A00(j2c2, hw8, (String) null), 7Br.A0w(10L), hw8.A01, false);
                            yoq = hw8.A0B;
                            do {
                                value2 = yoq.getValue();
                                iqm2 = (Iqm) value2;
                                message2 = thA00.getMessage();
                                if (message2 == null) {
                                    message2 = "Failed to create collection";
                                }
                                j26 = new J25();
                                j26.A00 = message2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq.AYl(value2, Iqm.A02(j26, iqm2)));
                        }
                    } else {
                        hw8 = (Hw7) this.A07;
                        j2c2 = (J2C) this.A08;
                        thA00 = 04J.A00(objA06);
                        if (thA00 != null) {
                            0sS.A0H("MomentViewerVM", "Failed to create collection", thA00);
                            RqG rqGA0h7 = HqC.A0h(hw8.A05);
                            int i10 = hw8.A00;
                            message = thA00.getMessage();
                            if (message == null) {
                                message = "collection_failed";
                            }
                            RqG.A03(rqGA0h7, message, 475532050, i10);
                            HqC.A0g(hw8.A04).A0A(Hw7.A00(j2c2, hw8, (String) null), 7Br.A0w(10L), hw8.A01, false);
                            yoq = hw8.A0B;
                            do {
                                value2 = yoq.getValue();
                                iqm2 = (Iqm) value2;
                                message2 = thA00.getMessage();
                                if (message2 == null) {
                                    message2 = "Failed to create collection";
                                }
                                j26 = new J25();
                                j26.A00 = message2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq.AYl(value2, Iqm.A02(j26, iqm2)));
                        }
                    }
                } catch (Exception e3) {
                    0sS.A0H("MomentViewerVM", "Unexpected error during save", e3);
                    RqG rqGA0h8 = HqC.A0h(((Hw7) this.A07).A05);
                    int i11 = ((Hw7) this.A07).A00;
                    String message5 = e3.getMessage();
                    if (message5 == null) {
                        message5 = "unexpected_error";
                    }
                    RqG.A03(rqGA0h8, message5, 475532050, i11);
                    HqC.A0g(((Hw7) this.A07).A04).A0A(Hw7.A00((J2C) this.A08, (Hw7) this.A07, (String) null), 7Br.A0w(15L), ((Hw7) this.A07).A01, false);
                    Yoq yoq4 = ((Hw7) this.A07).A0B;
                    do {
                        value = yoq4.getValue();
                        iqm = (Iqm) value;
                        String message6 = e3.getMessage();
                        if (message6 == null) {
                            message6 = "Unexpected error during save";
                        }
                        j25 = new J25();
                        j25.A00 = message6;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!yoq4.AYl(value, Iqm.A02(j25, iqm)));
                }
                break;
            case 3:
                1HI r6 = 1HI.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    04M.A01(objA00);
                    PIw pIw2 = (PIw) this.A07;
                    4OV r9 = PIw.A02;
                    r3 = pIw2.A01;
                    pIw = pIw2;
                    str = this.A09;
                    obj2 = this.A08;
                    oHc = (OHc) this.A01;
                    this.A02 = r3;
                    this.A03 = pIw2;
                    this.A04 = str;
                    this.A05 = obj2;
                    this.A06 = oHc;
                    this.A00 = 1;
                    if (r3.EAo(this) == r6) {
                        return r6;
                    }
                } else {
                    if (i12 != 1) {
                        throw 18k.A0i();
                    }
                    oHc = (OHc) this.A06;
                    obj2 = this.A05;
                    str = (String) this.A04;
                    pIw = (PIw) this.A03;
                    r3 = (5xu) this.A02;
                    04M.A01(objA00);
                }
                try {
                    1Dh r10 = PIw.A00(str);
                    0MK r11 = pIw.A00;
                    String strDA3 = Fv6.A0n(r11).DA3(r10);
                    if (strDA3 != null) {
                        try {
                            qJa = strDA3.length() == 0 ? QJa.A00 : (List) PIw.A02.A00(strDA3, new 4d0(AiClientAction.Companion.serializer()));
                        } catch (Exception unused) {
                            qJa = QJa.A00;
                        }
                        break;
                    } else {
                        qJa = QJa.A00;
                    }
                    List listA1S = QJb.A1S(QJb.A1D(qJa, Collections.singletonList(obj2)), oHc.A00);
                    1Dh r14 = PIw.A00(str);
                    String strA02 = PIw.A02.A02(listA1S, new 4d0(AiClientAction.Companion.serializer()));
                    5jn r0 = ANT.A0S(r11);
                    r0.FOy(r14, strA02);
                    r0.commit();
                    Unit unit2 = Unit.INSTANCE;
                    r3.G1m((Object) null);
                    return unit2;
                } catch (Throwable th2) {
                    r3.G1m((Object) null);
                    throw th2;
                }
            case 4:
                1HI r15 = 1HI.A02;
                int i13 = this.A00;
                try {
                    if (i13 == 0) {
                        04M.A01(objA00);
                        PushOnDemandControllerManager pushOnDemandControllerManager = (PushOnDemandControllerManager) this.A07;
                        2Fj r16 = (2Fj) this.A02;
                        InterstitialTrigger interstitialTrigger = (InterstitialTrigger) this.A03;
                        4Gb r17 = (4Gb) this.A04;
                        5zU r18 = (5zU) this.A01;
                        String str20 = this.A09;
                        this.A05 = null;
                        this.A06 = null;
                        this.A00 = 1;
                        objA00 = pushOnDemandControllerManager.A00(interstitialTrigger, r17, r16, str20, this, r18);
                        if (objA00 == r15) {
                            return r15;
                        }
                    } else {
                        if (i13 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA00);
                    }
                    quickPromotionDefinitionA1C = (QuickPromotionDefinition) objA00;
                } catch (Throwable th3) {
                    quickPromotionDefinitionA1C = 4HW.A1C(th3);
                }
                PushOnDemandControllerManager pushOnDemandControllerManager2 = (PushOnDemandControllerManager) this.A07;
                Throwable thA02 = 04J.A00(quickPromotionDefinitionA1C);
                if (thA02 != null) {
                    ((0KK) 18k.A0n(pushOnDemandControllerManager2.A02)).softReport("PushOnDemandControllerManager", 18j.A00(1233), thA02);
                }
                if (quickPromotionDefinitionA1C instanceof 04K) {
                    quickPromotionDefinitionA1C = null;
                }
                ((InterfaceC0705KoI) this.A08).ET7(quickPromotionDefinitionA1C);
                break;
            default:
                5zU r19 = (5zU) this.A06;
                1HI r20 = 1HI.A02;
                int i14 = this.A00;
                try {
                    if (i14 == 0) {
                        04M.A01(objA00);
                        Hg9 hg9 = new Hg9((FbUserSession) this.A08, (ThreadKey) this.A05, (HCX) this.A03, (Function3) this.A01, 1HX.A02(r19.getCoroutineContext()), (Yoq) this.A04, this.A09, (5Bx) null, 4);
                        this.A06 = null;
                        this.A07 = null;
                        this.A00 = 1;
                        if (7Hy.A01(this, hg9, 20000L) == r20) {
                            return r20;
                        }
                    } else {
                        if (i14 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA00);
                    }
                    3Bf.A00((Object) null, JEN.A05, (Yoq) this.A02);
                } catch (CancellationException e4) {
                    3Bf.A00((Object) null, JEN.A02, (Yoq) this.A02);
                    throw e4;
                } catch (4Lh unused2) {
                    3Bf.A00((Object) null, JEN.A03, (Yoq) this.A02);
                    0sS.A0F("AiMemesPrefetchManager", "AI memes prefetch timed out");
                } catch (Exception e5) {
                    3Bf.A00((Object) null, JEN.A03, (Yoq) this.A02);
                    0sS.A0H("AiMemesPrefetchManager", "AI memes prefetch failed", e5);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfA(FbUserSession fbUserSession, ThreadKey threadKey, HCX hcx, String str, 5Bx r6, Function3 function3, Yoq yoq, Yoq yoq2) {
        super(2, r6);
        this.A02 = yoq;
        this.A01 = function3;
        this.A08 = fbUserSession;
        this.A09 = str;
        this.A05 = threadKey;
        this.A03 = hcx;
        this.A04 = yoq2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfA(InterstitialTrigger interstitialTrigger, 4Gb r3, InterfaceC0705KoI interfaceC0705KoI, 2Fj r5, PushOnDemandControllerManager pushOnDemandControllerManager, String str, 5Bx r8, 5zU r9) {
        super(2, r8);
        this.A08 = interfaceC0705KoI;
        this.A07 = pushOnDemandControllerManager;
        this.A02 = r5;
        this.A03 = interstitialTrigger;
        this.A04 = r3;
        this.A01 = r9;
        this.A09 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfA(FbUserSession fbUserSession, 1ck r3, ImmersiveProfileV2Repository immersiveProfileV2Repository, Oca oca, String str, 5Bx r7) {
        super(2, r7);
        this.A08 = fbUserSession;
        this.A09 = str;
        this.A02 = oca;
        this.A07 = immersiveProfileV2Repository;
        this.A01 = r3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfA(OHc oHc, PIw pIw, AiClientAction aiClientAction, String str, 5Bx r6) {
        super(2, r6);
        this.A07 = pIw;
        this.A09 = str;
        this.A08 = aiClientAction;
        this.A01 = oHc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfA(J2C j2c, Hw7 hw7, String str, 5Bx r5) {
        super(2, r5);
        this.A08 = j2c;
        this.A07 = hw7;
        this.A09 = str;
    }
}
