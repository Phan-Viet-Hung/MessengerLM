package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIJ extends Vuz implements Function3 {
    public final int $t = 0;
    public Object A00;
    public Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIJ(MAE mae, WriteWithAICreationViewModel writeWithAICreationViewModel, InterfaceC6719NSn interfaceC6719NSn, 5Bx r5) {
        super(3, r5);
        this.A03 = writeWithAICreationViewModel;
        this.A00 = interfaceC6719NSn;
        this.A02 = mae;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        NIJ nij;
        5Bx r7 = (5Bx) obj3;
        if (this.$t != 0) {
            nij = new NIJ((MAE) this.A02, (WriteWithAICreationViewModel) this.A03, (InterfaceC6719NSn) this.A00, r7);
        } else {
            nij = new NIJ((C4022M8t) this.A03, (AbstractC4272MIv) this.A02, r7);
            nij.A00 = obj;
        }
        nij.A01 = obj2;
        return nij.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e8  */
    public final Object invokeSuspend(Object obj) throws 0Up {
        Context context;
        int i;
        boolean z;
        int i2;
        C4838McU c4838McU;
        boolean z2;
        int i3;
        7HS r15;
        C5161Mi0 c5161Mi0;
        MEJ mej;
        ImagineSource imagineSource;
        C6225N7d c6225N7d;
        C4768MbL c4768MbL;
        List list;
        String str;
        String str2;
        if (this.$t != 0) {
            Object obj2 = this.A01;
            04M.A01(obj);
            WriteWithAICreationViewModel writeWithAICreationViewModel = (WriteWithAICreationViewModel) this.A03;
            AbstractC4348MLt abstractC4348MLt = AbstractC1600L6t.A0s(writeWithAICreationViewModel.A0A).A01;
            if (abstractC4348MLt instanceof MAE) {
                MAE mae = (MAE) abstractC4348MLt;
                List list2 = mae.A03;
                if (list2.isEmpty()) {
                    boolean z3 = obj2 instanceof CancellationException;
                    InterfaceC6719NSn interfaceC6719NSn = (InterfaceC6719NSn) this.A00;
                    MAE mae2 = (MAE) this.A02;
                    String str3 = null;
                    if (mae2 != null) {
                        list = mae2.A03;
                        str = mae2.A00;
                        str2 = mae2.A01;
                        str3 = mae2.A02;
                    } else {
                        list = null;
                        str = null;
                        str2 = null;
                    }
                    WriteWithAICreationViewModel.A05(writeWithAICreationViewModel, AbstractC1600L6t.A0s(writeWithAICreationViewModel.A0A).A03, interfaceC6719NSn, str, str2, str3, AbstractC1600L6t.A0s(writeWithAICreationViewModel.A0A).A05, list, z3);
                } else {
                    InterfaceC6719NSn interfaceC6719NSn2 = (InterfaceC6719NSn) this.A00;
                    List list3 = mae.A04;
                    ArrayList arrayListA0z = 001.A0z();
                    for (Object obj3 : list3) {
                        if (obj3 instanceof C6225N7d) {
                            arrayListA0z.add(obj3);
                        }
                    }
                    WriteWithAICreationViewModel.A07(writeWithAICreationViewModel, interfaceC6719NSn2, mae.A00, mae.A01, mae.A02, AbstractC1600L6t.A0s(writeWithAICreationViewModel.A0A).A05, arrayListA0z, false, false, true);
                    Integer num = writeWithAICreationViewModel.A06.A05;
                    if ((num == 0Rv.A15 || num == 0Rv.A0I) && (c6225N7d = (C6225N7d) QJb.A0y(list2)) != null && (c4768MbL = c6225N7d.A01) != null) {
                        String str4 = c4768MbL.A01;
                        Yoq yoq = writeWithAICreationViewModel.A0A;
                        C5163Mi2.A01(yoq.getValue(), str4, yoq);
                    }
                }
            }
        } else {
            Object obj4 = this.A00;
            C3944M5j c3944M5j = (C3944M5j) this.A01;
            04M.A01(obj);
            C4022M8t c4022M8t = (C4022M8t) this.A03;
            C3955M5u c3955M5u = (C3955M5u) ((AbstractC4272MIv) this.A02);
            boolean zA1U = 001.A1U(c3955M5u.A00);
            boolean z4 = c3955M5u.A01;
            if (z4) {
                context = ((MmD) c4022M8t).A00;
                i = 2132029385;
            } else {
                EnumC4100MBu enumC4100MBu = c4022M8t.A0C.A05;
                if (enumC4100MBu == EnumC4100MBu.APPLY) {
                    context = ((MmD) c4022M8t).A00;
                    i = 2132029363;
                } else if (enumC4100MBu == EnumC4100MBu.SEND) {
                    context = ((MmD) c4022M8t).A00;
                    i = 2132029386;
                } else if (enumC4100MBu == EnumC4100MBu.DONE) {
                    context = ((MmD) c4022M8t).A00;
                    i = 2132029374;
                } else {
                    if (enumC4100MBu != EnumC4100MBu.NEXT) {
                        throw 001.A0O("Unexpected action button");
                    }
                    context = ((MmD) c4022M8t).A00;
                    i = 2132029380;
                }
            }
            String string = context.getString(i);
            boolean z5 = obj4 instanceof C3937M5c;
            if (z5) {
                ImagineCreateParams imagineCreateParams = c4022M8t.A0C;
                if (imagineCreateParams.A06 != ImagineFeature.EDIT_BACKGROUND) {
                    z = imagineCreateParams.A07 != ImagineSource.A0H;
                }
            }
            ImagineCreateParams imagineCreateParams2 = c4022M8t.A0C;
            ImagineFeature imagineFeature = imagineCreateParams2.A06;
            ImagineFeature imagineFeature2 = ImagineFeature.EDIT_BACKGROUND;
            if (imagineFeature == imagineFeature2 || imagineCreateParams2.A07 == ImagineSource.A0H) {
                i2 = 2132029261;
            } else {
                i2 = 2132029270;
                if (z5) {
                    i2 = 2132029395;
                }
            }
            if (imagineFeature == ImagineFeature.EDIT || imagineFeature == imagineFeature2 || imagineFeature == ImagineFeature.EDIT_BACKDROP || (imagineSource = imagineCreateParams2.A07) == ImagineSource.A0U || imagineSource == ImagineSource.A0T || z5) {
                Integer num2 = 0Rv.A01;
                csz.A0t(c3944M5j, "null cannot be cast to non-null type com.meta.metaai.imagine.creation.impl.viewmodel.ImagineScreenNavigationState.EditScreen");
                boolean z6 = c3944M5j.A07;
                c4838McU = new C4838McU(null, z6 ? MGY.A2b : MGY.A1M, z6 ? MGY.A2U : MGY.A1M, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, string, num2, string, new L7P(5, c4022M8t, z4), z6);
            } else {
                c4838McU = null;
            }
            switch (imagineFeature.ordinal()) {
                case 0:
                    mej = null;
                    c5161Mi0 = new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, new L7L(7, c4022M8t, obj4, zA1U), 2132029433);
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                case 3:
                case 4:
                case 5:
                    if (csz.areEqual(obj4, C3937M5c.A00)) {
                        z2 = true;
                        i3 = 2132029434;
                        r15 = 7HS.A11;
                    } else {
                        if (!csz.areEqual(obj4, C3938M5d.A00)) {
                            throw 18k.A1A();
                        }
                        if (imagineFeature == ImagineFeature.EDIT_BACKDROP) {
                            csz.A0t(c3944M5j, "null cannot be cast to non-null type com.meta.metaai.imagine.creation.impl.viewmodel.ImagineScreenNavigationState.EditScreen");
                            if (!c3944M5j.A09) {
                                z2 = true;
                                i3 = 2132029434;
                                r15 = 7HS.A11;
                            }
                        }
                        z2 = false;
                        i3 = 2132029433;
                        r15 = 7HS.A0v;
                    }
                    mej = null;
                    c5161Mi0 = new C5161Mi0(r15, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, new C6604NOb(c4022M8t, 15, z2), i3);
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    mej = null;
                    c5161Mi0 = new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, new L7L(8, c4022M8t, obj4, zA1U), 2132029433);
                    break;
                default:
                    throw 18k.A1A();
            }
            c4022M8t.A0N(C5341Mml.A00(null, null, mej, null, c4022M8t.A0G, c5161Mi0, null, null, context.getString(i2), null, (c4022M8t.A0W || c4838McU == null) ? QJa.A00 : Collections.singletonList(c4838McU), null, 1073741354, 2J6.A07(), false, z, true, false, false, false, false));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIJ(C4022M8t c4022M8t, AbstractC4272MIv abstractC4272MIv, 5Bx r4) {
        super(3, r4);
        this.A03 = c4022M8t;
        this.A02 = abstractC4272MIv;
    }
}
