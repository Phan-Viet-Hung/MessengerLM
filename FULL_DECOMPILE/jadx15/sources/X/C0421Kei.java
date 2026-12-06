package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import kotlin.Unit;

/* JADX INFO: renamed from: X.Kei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0421Kei extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0421Kei(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, String str2, String str3, String str4, 5Bx r12, int i) {
        super(2, r12);
        this.$t = i;
        this.A04 = obj3;
        this.A02 = obj5;
        this.A03 = obj2;
        this.A0A = str;
        this.A09 = str2;
        this.A08 = str3;
        this.A07 = str4;
        this.A06 = obj4;
        this.A01 = obj;
        this.A05 = obj6;
    }

    public final 5Bx create(Object obj, 5Bx r15) {
        Object obj2;
        String str;
        Object obj3;
        String str2;
        String str3;
        String str4;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        int i;
        if (this.$t != 0) {
            obj4 = this.A04;
            obj7 = this.A02;
            obj6 = this.A03;
            str = this.A0A;
            str3 = this.A09;
            str4 = this.A08;
            str2 = this.A07;
            obj2 = this.A06;
            obj5 = this.A01;
            obj3 = this.A05;
            i = 1;
        } else {
            obj2 = this.A06;
            str = this.A0A;
            obj3 = this.A05;
            str2 = this.A07;
            str3 = this.A09;
            str4 = this.A08;
            obj4 = this.A04;
            obj5 = this.A01;
            obj6 = this.A03;
            obj7 = this.A02;
            i = 0;
        }
        return new C0421Kei(obj5, obj6, obj4, obj2, obj7, obj3, str, str3, str4, str2, r15, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        if (this.$t == 0) {
            1HI r2 = 1HI.A02;
            if (this.A00 != 0) {
                04M.A01(obj);
            } else {
                04M.A01(obj);
                AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = (AdvancedSafeBrowsingUrlSyncHandler) this.A06;
                String str = this.A0A;
                Object obj2 = this.A05;
                String str2 = this.A07;
                String str3 = this.A09;
                String str4 = this.A08;
                Number number = (Number) this.A04;
                Integer numA0v = number != null ? 7Br.A0v(number.intValue()) : null;
                InterfaceC0694Ko7 interfaceC0694Ko7 = (InterfaceC0694Ko7) this.A01;
                Integer num = (Integer) this.A03;
                JLZ jlz = (JLZ) this.A02;
                this.A00 = 1;
                if (AdvancedSafeBrowsingUrlSyncHandler.A01(jlz, advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, numA0v, num, obj2, str, str2, str3, str4, this) == r2) {
                    return r2;
                }
            }
        } else {
            if (this.A00 != 0) {
                throw 18k.A0i();
            }
            04M.A01(obj);
            7gt r7 = (InterfaceC0804Kpu) this.A04;
            St1 st1 = (St1) this.A02;
            FbUserSession fbUserSessionA01 = Sxv.A01(st1);
            Fragment fragment = (Fragment) this.A03;
            String str5 = this.A09;
            String str6 = this.A08;
            String str7 = this.A07;
            ThreadKey threadKey = (ThreadKey) this.A06;
            HkQ hkQ = (Context) this.A01;
            csz.A0o(fragment);
            csz.A0g(str5);
            4HX.A1R(str6, str7, threadKey, hkQ);
            LiveData liveDataA0E = HqD.A0E(fbUserSessionA01, threadKey);
            liveDataA0E.observe(fragment.getViewLifecycleOwner(), new HG1(fragment, liveDataA0E, fbUserSessionA01, hkQ, new VAt(st1, (Kn2) this.A05), r7, threadKey, str7, str5, str6));
        }
        return Unit.INSTANCE;
    }
}
