package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRP implements HnX {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JM7 A01;
    public final /* synthetic */ IzQ A02;
    public final /* synthetic */ JSY A03;
    public final /* synthetic */ Jlh A04;

    public KRP(FbUserSession fbUserSession, JM7 jm7, IzQ izQ, JSY jsy, Jlh jlh) {
        this.A02 = izQ;
        this.A00 = fbUserSession;
        this.A03 = jsy;
        this.A04 = jlh;
        this.A01 = jm7;
    }

    public void EZm(View view) {
        if (view == null) {
            throw 001.A0P();
        }
        IzQ.A03(view, this.A01, this.A03, this.A04);
    }

    public void ExP(View view) {
        if (view == null) {
            throw 001.A0P();
        }
        IzQ.A04(view, this.A01, this.A03, this.A04);
    }

    public void F3z(View view) {
        if (view == null) {
            throw 001.A0P();
        }
        JSY jsy = this.A03;
        Jlh jlh = this.A04;
        JM7 jm7 = this.A01;
        if (jlh != null) {
            jlh.A01.A01(JGE.A04, jlh.A02._promotionId);
        }
        RpL rpL = jsy.A01;
        if (rpL != null) {
            rpL.A06(jm7 != null ? jm7.A00 : null);
            View.OnClickListener onClickListener = jsy.A00;
            if (onClickListener == null || !RpL.A03(rpL.A0C._secondaryAction)) {
                return;
            }
            onClickListener.onClick(view);
        }
    }
}
