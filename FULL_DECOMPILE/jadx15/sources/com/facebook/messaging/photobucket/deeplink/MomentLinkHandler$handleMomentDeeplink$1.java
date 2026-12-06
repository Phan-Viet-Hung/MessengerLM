package com.facebook.messaging.photobucket.deeplink;

import X.001;
import X.04J;
import X.04K;
import X.04M;
import X.0SF;
import X.0YG;
import X.18j;
import X.18k;
import X.18l;
import X.18m;
import X.19I;
import X.1EX;
import X.1G9;
import X.1HI;
import X.3CK;
import X.5Bx;
import X.7Br;
import X.7Bt;
import X.B7e;
import X.B7g;
import X.Fv5;
import X.Fv7;
import X.HqB;
import X.HqC;
import X.HqD;
import X.HqE;
import X.HvU;
import X.I0h;
import X.Kf1;
import X.Skh;
import X.Vuz;
import X.csz;
import X.fum;
import X.gOI;
import X.gOJ;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photobucket.data.MomentParticipant;
import com.facebook.messaging.photobucket.data.SavedMoment;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.photobucket.deeplink.MomentLinkHandler$handleMomentDeeplink$1", f = "MomentLinkHandler.kt", l = {79}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MomentLinkHandler$handleMomentDeeplink$1 extends Vuz implements fum {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 0YG $fragmentManager;
    public final /* synthetic */ String $linkHash;
    public final /* synthetic */ 19I $momentRepository$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentLinkHandler$handleMomentDeeplink$1(Activity activity, 0YG r3, FbUserSession fbUserSession, 19I r5, String str, 5Bx r7) {
        super(2, r7);
        this.$linkHash = str;
        this.$momentRepository$delegate = r5;
        this.$fragmentManager = r3;
        this.$fbUserSession = fbUserSession;
        this.$activity = activity;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        String str = this.$linkHash;
        19I r4 = this.$momentRepository$delegate;
        return new MomentLinkHandler$handleMomentDeeplink$1(this.$activity, this.$fragmentManager, this.$fbUserSession, r4, str, r9);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        long j;
        I0h i0h;
        Object objA00 = obj;
        1HI r5 = 1HI.A02;
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            04M.A01(objA00);
            3CK r4 = 1EX.A00();
            Kf1 kf1 = new Kf1(this.$momentRepository$delegate, this.$linkHash, null, 15);
            this.label = 1;
            objA00 = 1G9.A00(this, r4, kf1);
            if (objA00 == r5) {
                return r5;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
        }
        Object obj2 = ((04J) objA00).value;
        String str = this.$linkHash;
        0YG r13 = this.$fragmentManager;
        FbUserSession fbUserSession = this.$fbUserSession;
        boolean z2 = !(obj2 instanceof 04K);
        long j2 = 0;
        String strA00 = 18j.A00(1349);
        if (z2) {
            SavedMoment savedMoment = (SavedMoment) obj2;
            List list = savedMoment.A09;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        j = 2;
                        break;
                    }
                    if (Fv5.A1b(fbUserSession, ((MomentParticipant) it.next()).A01)) {
                        j = 0;
                        break;
                    }
                }
            } else {
                z = false;
                j = 2;
                break;
            }
            String strA0f = 18l.A0f();
            B7e b7eA0f = HqC.A0f();
            String str2 = savedMoment.A03;
            String str3 = savedMoment.A02;
            HqD.A1K(new B7g((Long) null, Skh.A1S(savedMoment.A07), 7Br.A0w(j), (Long) null, (Long) null, (Long) null, (Long) null, str2, str3, savedMoment.A01), b7eA0f, strA0f, 0L);
            if (z) {
                csz.A0n(str2);
                i0h = I0h.A02((Long) null, str2, strA0f, str3, (String) null, 0L);
            } else {
                String str4 = savedMoment.A06;
                boolean zA1U = 18m.A1U(str2, str);
                i0h = new I0h();
                i0h.A05 = savedMoment;
                Bundle bundleA06 = 001.A06();
                bundleA06.putString("moment_id", str2);
                bundleA06.putString("link_hash", str);
                bundleA06.putInt("start_index", zA1U ? 1 : 0);
                if (str4 != null) {
                    bundleA06.putString("title", str4);
                }
                bundleA06.putLong("entrypoint", 0L);
                bundleA06.putString("moments_session_id", strA0f);
                bundleA06.putString("client_moment_id", str3);
                i0h.setArguments(bundleA06);
            }
            HqE.A0A(i0h, r13).A07();
        }
        String str5 = this.$linkHash;
        Activity activity = this.$activity;
        Throwable thA00 = 04J.A00(obj2);
        if (thA00 != null) {
            7Br.A1W("Failed to resolve moment from link hash: linkHash=", str5, thA00, strA00);
            7Bt.A0T().softReport(18j.A00(1374), 0SF.A0b("Failed to resolve moment from link hash: linkHash=", str5), thA00);
            if (thA00 instanceof gOJ) {
                j2 = 8;
            } else if (thA00 instanceof gOI) {
                j2 = 7;
            }
            HqC.A0f().A09(new B7g((Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (String) null, 001.A0a(), (String) null), (Long) null, 0L, j2);
            HvU hvUA05 = Fv7.A0p().A05(activity);
            HqB.A0n(activity, hvUA05, 2132034598);
            hvUA05.A07((DialogInterface.OnClickListener) null);
            hvUA05.A0E();
        }
        return Unit.INSTANCE;
    }
}
