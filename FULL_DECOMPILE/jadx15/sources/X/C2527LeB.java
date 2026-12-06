package X;

import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LeB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2527LeB extends DataClassSuper implements NS4 {
    public MLS A00;

    public static C2527LeB A00(Drawable drawable, CallerContext callerContext, EnumC4057MAc enumC4057MAc, MLS mls, String str) {
        mls.A03 = enumC4057MAc;
        mls.A04 = str;
        mls.A00 = drawable;
        mls.A01 = callerContext;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2527LeB c2527LeB = new C2527LeB();
        c2527LeB.A00 = mls;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2527LeB;
    }

    @Override // X.NS4
    public MWK E9D(1PS r15, boolean z) {
        MLS mls = this.A00;
        String str = mls.A05;
        return new MWK(new FDSProfilePhoto(mls.A00, mls.A01, 1js.A2N, null, null, mls.A02, mls.A03, null, null, str, mls.A04, null, false).A05(r15));
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2527LeB) && csz.areEqual(this.A00, ((C2527LeB) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
