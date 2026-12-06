package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NGs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6444NGs extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6444NGs(Object obj, Object obj2, String str, 5Bx r5, int i, int i2) {
        super(2, r5);
        this.$t = i2;
        this.A02 = obj;
        this.A04 = str;
        this.A03 = obj2;
        this.A01 = i;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        int i;
        Object obj2;
        String str;
        int i2;
        int i3 = this.$t;
        Object obj3 = this.A02;
        if (i3 != 0) {
            str = this.A04;
            obj2 = this.A03;
            i = this.A01;
            i2 = 1;
        } else {
            i = this.A01;
            obj2 = this.A03;
            str = this.A04;
            i2 = 0;
        }
        return new C6444NGs(obj3, obj2, str, r9, i, i2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objA05 = obj;
        if (this.$t == 0) {
            1HI r2 = 1HI.A02;
            int i = this.A00;
            if (i != 0) {
                if (i != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                return obj;
            }
            04M.A01(obj);
            ArrayList arrayListA0z = 001.A0z();
            ArrayList arrayListA0z2 = 001.A0z();
            for (User user : (List) this.A02) {
                if (user.A1S != null) {
                    String str2 = user.A0b.displayName;
                    if (str2 == null) {
                        str2 = "";
                    }
                    arrayListA0z.add(39C.A03(str2, 7Br.A0v(this.A01)));
                } else {
                    arrayListA0z2.add(7Br.A0w(7Bs.A07(user)));
                }
            }
            Gjn gjnA00 = CuckooApiManager.A00((CuckooApiManager) this.A03);
            String str3 = this.A04;
            5He r0 = ((MailboxFeature) gjnA00).mMailboxApiHandleMetaProvider.Amp(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(r0);
            18m.A15(mailboxFutureImpl, r0, new NkD(mailboxFutureImpl, arrayListA0z, gjnA00, arrayListA0z2, str3, 1), false);
            this.A00 = 1;
            Object objA01 = 4lh.A01(mailboxFutureImpl, this);
            return objA01 == r2 ? r2 : objA01;
        }
        1HI r3 = 1HI.A02;
        int i2 = this.A00;
        if (i2 != 0) {
            04M.A01(obj);
            if (i2 != 1) {
                str = (String) objA05;
                if (str != null) {
                    C1744LCw.A03((C1744LCw) this.A03, null, str, "CANVAS_IMAGE");
                }
            }
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        Context context = (Context) this.A02;
        String str4 = this.A04;
        long jA07 = 1KD.A01.A07();
        this.A00 = 1;
        objA05 = AbstractC5322MmR.A05(context, str4, this, jA07);
        if (objA05 == r3) {
            return r3;
        }
        Bitmap bitmap = (Bitmap) objA05;
        if (bitmap != null && bitmap.getHeight() != 0) {
            02y r9 = AbstractC1603L6w.A0s(bitmap.getWidth(), bitmap.getHeight());
            ImagineEditCanvasRepository imagineEditCanvasRepository = ((C1744LCw) this.A03).A03;
            int i3 = this.A01;
            String str5 = this.A04;
            this.A00 = 2;
            objA05 = imagineEditCanvasRepository.A03(bitmap, str5, r9, this, i3);
            if (objA05 == r3) {
                return r3;
            }
            str = (String) objA05;
            if (str != null) {
                C1744LCw.A03((C1744LCw) this.A03, null, str, "CANVAS_IMAGE");
            }
        }
        return Unit.INSTANCE;
    }
}
