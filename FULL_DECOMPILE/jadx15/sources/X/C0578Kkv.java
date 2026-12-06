package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.util.LruCache;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kkv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0578Kkv extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C0578Kkv(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Object obj;
        switch (this.$t) {
            case 0:
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A01;
                csz.A0n(interfaceC6707NSb);
                csz.A0o(threadKey);
                elp elpVarA0c = HqC.A0c(interfaceC6707NSb);
                JGx jGx = JGx.A02;
                JHG jhg = JHG.A0B;
                elpVarA0c.A0B(new dPS((JHN) null, jGx, JHD.A07, jhg, jhg, (Integer) null, (Integer) null, threadKey.A1b() ? 18m.A0j(threadKey) : null, (String) null, QJa.A00, 4NS.A0N()));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Ay6 ay6 = (Ay6) this.A02;
                InterfaceC0780KpV interfaceC0780KpV = (InterfaceC0780KpV) 19I.A0F(ay6.A06);
                FbUserSession fbUserSession = ay6.A02;
                View view = (View) this.A01;
                8eU r3 = (8eU) this.A00;
                interfaceC0780KpV.E8I(view, null, r3, JcP.A00(r3), fbUserSession);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String str = BqJ.A00;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                Parcelable parcelable = (ThreadKey) this.A02;
                Long lA0q = 4HW.A0q(parcelable);
                csz.A0n(fbUserSession2);
                BqJ.A00(C9C.A0Y, fbUserSession2, lA0q, (java.util.Map) null, 419, 1, 16);
                Intent action = 4HW.A0D().setAction("com.facebook.orca.notify.SECURE_VIEW");
                String strA00 = 4HV.A00(50);
                LruCache lruCache = 09E.A00;
                Intent intentPutExtra = action.setData(Uri.parse(strA00)).putExtra(4HV.A00(36), parcelable);
                csz.A0a(intentPutExtra);
                0e7.A09((Context) this.A00, intentPutExtra);
                break;
            case 3:
                FbUserSession fbUserSession3 = (FbUserSession) this.A02;
                7l8 r1 = (7l8) this.A00;
                MigColorScheme migColorScheme = (MigColorScheme) this.A01;
                18m.A1A(fbUserSession3, r1, migColorScheme);
                C0232KWi c0232KWi = new C0232KWi();
                c0232KWi.A00 = fbUserSession3;
                c0232KWi.A01 = r1;
                c0232KWi.A02 = migColorScheme;
                obj = c0232KWi;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            default:
                FbUserSession fbUserSession4 = (FbUserSession) this.A02;
                7l8 r2 = (7l8) this.A00;
                MigColorScheme migColorScheme2 = (MigColorScheme) this.A01;
                18m.A1A(fbUserSession4, r2, migColorScheme2);
                C0233KWj c0233KWj = new C0233KWj();
                c0233KWj.A00 = fbUserSession4;
                c0233KWj.A01 = r2;
                c0233KWj.A02 = migColorScheme2;
                obj = c0233KWj;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
        }
        return Unit.INSTANCE;
    }
}
