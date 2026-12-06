package X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonController;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRU implements InterfaceC0806Kpw {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KRU(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0806Kpw
    public final void FEB() throws 0S4 {
        String strA0b;
        if (this.$t != 0) {
            IyF iyF = (IyF) this.A01;
            PauseReasonController pauseReasonController = iyF.A01;
            Object objA0w = Fv3.A0w(this.A00);
            csz.A0n(objA0w);
            Function1 function1 = pauseReasonController.A00;
            if (function1 != null) {
                function1.invoke(objA0w);
            }
            iyF.A04.invoke();
            return;
        }
        I0n i0n = (I0n) this.A01;
        int i = i0n.A00;
        AbstractList abstractList = (AbstractList) this.A00;
        if (i < abstractList.size()) {
            K5e k5e = (K5e) 19I.A0F(i0n.A0W);
            FbUserSession fbUserSession = i0n.A02;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            List listSubList = abstractList.subList(i0n.A00, abstractList.size());
            csz.A0a(listSubList);
            ArrayList arrayListA02 = 39B.A02(listSubList);
            Iterator it = listSubList.iterator();
            while (it.hasNext()) {
                HqF.A10(arrayListA02, it);
            }
            k5e.A07(fbUserSession, arrayListA02, i0n.A00);
        }
        5KX r0 = i0n.A03;
        if (r0 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        if (r0.E4M()) {
            Parcelable parcelable = i0n.requireArguments().getParcelable("member_list_source");
            5KX r2 = i0n.A03;
            if (parcelable != null) {
                if (r2 == null) {
                    csz.A0x("contentViewManager");
                    throw 0S4.createAndThrow();
                }
                strA0b = 0SF.A0b("CommunityMemberFragment", 002.A0N("_", parcelable));
            } else {
                if (r2 == null) {
                    csz.A0x("contentViewManager");
                    throw 0S4.createAndThrow();
                }
                strA0b = "CommunityMemberFragment";
            }
            r2.FUk(strA0b);
        }
    }
}
