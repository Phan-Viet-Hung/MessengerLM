package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.data.model.StatusElementModel;

/* JADX INFO: renamed from: X.Lr3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3313Lr3 extends 1NX {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final StatusElementModel A02;
    public final Integer A03;

    public C3313Lr3(FbUserSession fbUserSession, MigColorScheme migColorScheme, StatusElementModel statusElementModel, Integer num) {
        csz.A0o(migColorScheme);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        this.A02 = statusElementModel;
        this.A03 = num;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r22) throws 0Up {
        float f;
        float f2;
        float f3;
        float f4;
        1Rt r4;
        1Jx c3520LuP;
        csz.A0q(r22, 0);
        StatusElementModel.StatusPhotoElementModel statusPhotoElementModel = this.A02;
        if (statusPhotoElementModel == null) {
            return null;
        }
        int iIntValue = this.A03.intValue();
        if (iIntValue == 0) {
            f = 32.0f;
            f2 = 8.0f;
            f3 = 8.0f;
            f4 = 2.0f;
            r4 = 2QL.A0J(AbstractC1600L6t.A0S(), Fv8.A0o(), 1S9.A06(2J6.A0a()));
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            f = 24.0f;
            f3 = 6.0f;
            f4 = 1.5f;
            f2 = -8.0f;
            r4 = AbstractC1603L6w.A0L(AbstractC1600L6t.A0S(), 2J6.A0c(-2.0f));
        }
        1Rt r11 = 2QL.A00(MR9.A00(r22, new C5073MgV(Fv7.A0w(f4), Integer.valueOf(this.A01.DCs())), Fv7.A0w(f3)), 20Y.A0D(Fv7.A0X(r4, f), f2));
        1Rz r1 = Fv3.A0a();
        float f5 = f3 - f4;
        if (!(statusPhotoElementModel instanceof StatusElementModel.StatusPhotoElementModel)) {
            if (statusPhotoElementModel instanceof StatusElementModel.StatusGifElementModel) {
                c3520LuP = new C3520LuP((StatusElementModel.StatusGifElementModel) statusPhotoElementModel, null, f, f5, 0.0f);
            }
            return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r1.A00, false);
        }
        c3520LuP = new C3591LvY(this.A00, statusPhotoElementModel, null, f, f5, 0.0f);
        r1.A00(c3520LuP);
        return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r1.A00, false);
    }
}
