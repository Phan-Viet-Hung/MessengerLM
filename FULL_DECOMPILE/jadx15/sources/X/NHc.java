package X;

import android.graphics.Bitmap;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHc extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final int A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHc(ImagineGenerationImageRepository imagineGenerationImageRepository, String str, 5Bx r4, int i) {
        super(2, r4);
        this.$t = 0;
        this.A03 = imagineGenerationImageRepository;
        this.A04 = str;
        this.A02 = i;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        Object obj2;
        Object obj3;
        int i;
        String str;
        int i2;
        switch (this.$t) {
            case 0:
                NHc nHc = new NHc((ImagineGenerationImageRepository) this.A03, this.A04, r12, this.A02);
                nHc.A01 = obj;
                return nHc;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A03;
                obj3 = this.A01;
                i = this.A02;
                str = this.A04;
                i2 = 1;
                break;
            default:
                obj2 = this.A03;
                obj3 = this.A01;
                i = this.A02;
                str = this.A04;
                i2 = 2;
                break;
        }
        return new NHc(obj3, obj2, str, r12, i, i2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:13:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    public final Object invokeSuspend(Object obj) throws Exception {
        ?? A02;
        String str;
        Yoq yoq;
        String str2;
        int i;
        Object value;
        C4792Mbj c4792Mbj;
        String str3;
        C4792Mbj c4792MbjA01;
        1HI r2;
        int i2;
        ImagineEditRepository imagineEditRepository;
        Bitmap bitmap;
        int i3;
        String str4;
        NRF nrf;
        Object objA05;
        switch (this.$t) {
            case 0:
                8Jm r3 = (afs) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                boolean z = r3 instanceof M4F;
                if (z) {
                    ImagineError imagineError = (ImagineError) ((M4F) r3).A00;
                    csz.A0n(imagineError);
                    C3961M6f c3961M6f = new C3961M6f();
                    c3961M6f.A00 = imagineError;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A02 = Collections.singletonList(c3961M6f);
                } else {
                    if (!(r3 instanceof 8Jm)) {
                        throw 18k.A1A();
                    }
                    Iterable iterable = (Iterable) r3.A00;
                    A02 = 39B.A02(iterable);
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        A02.add(new C3962M6g((ImagineGeneratedMedia) it.next()));
                    }
                }
                if (r3 instanceof 8Jm) {
                    ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) QJb.A0y((List) r3.A00);
                    if (imagineGeneratedMedia != null) {
                        str = imagineGeneratedMedia.A09;
                    }
                    yoq = ((ImagineGenerationImageRepository) this.A03).A0A;
                    str2 = this.A04;
                    i = this.A02;
                    do {
                        value = yoq.getValue();
                        c4792Mbj = (C4792Mbj) value;
                        if (c4792Mbj == null) {
                            c4792MbjA01 = null;
                        } else {
                            str3 = str;
                            if (str == null) {
                                str3 = str2;
                            }
                            c4792MbjA01 = ImagineGenerationImageRepository.A01(c4792Mbj, null, str3, A02, i);
                        }
                    } while (!yoq.AYl(value, c4792MbjA01));
                    return Unit.INSTANCE;
                }
                if (!z) {
                    throw 18k.A1A();
                }
                str = null;
                yoq = ((ImagineGenerationImageRepository) this.A03).A0A;
                str2 = this.A04;
                i = this.A02;
                do {
                    value = yoq.getValue();
                    c4792Mbj = (C4792Mbj) value;
                    if (c4792Mbj == null) {
                        c4792MbjA01 = null;
                    } else {
                        str3 = str;
                        if (str == null) {
                            str3 = str2;
                        }
                        c4792MbjA01 = ImagineGenerationImageRepository.A01(c4792Mbj, null, str3, A02, i);
                    }
                } while (!yoq.AYl(value, c4792MbjA01));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r2 = 1HI.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    C1745LCx c1745LCx = (C1745LCx) this.A03;
                    imagineEditRepository = c1745LCx.A03;
                    bitmap = (Bitmap) this.A01;
                    i3 = this.A02;
                    str4 = this.A04;
                    nrf = c1745LCx.A01;
                    this.A00 = i2;
                    objA05 = imagineEditRepository.A05(bitmap, nrf, str4, this, i3);
                    if (objA05 == r2) {
                        return r2;
                    }
                    return objA05;
                }
                04M.A01(obj);
                return obj;
            default:
                r2 = 1HI.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    LCo lCo = (LCo) this.A03;
                    imagineEditRepository = lCo.A04;
                    bitmap = (Bitmap) this.A01;
                    i3 = this.A02;
                    str4 = this.A04;
                    nrf = lCo.A02;
                    this.A00 = i2;
                    objA05 = imagineEditRepository.A05(bitmap, nrf, str4, this, i3);
                    if (objA05 == r2) {
                        return r2;
                    }
                    return objA05;
                }
                04M.A01(obj);
                return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHc(Object obj, Object obj2, String str, 5Bx r5, int i, int i2) {
        super(2, r5);
        this.$t = i2;
        this.A03 = obj2;
        this.A01 = obj;
        this.A02 = i;
        this.A04 = str;
    }
}
