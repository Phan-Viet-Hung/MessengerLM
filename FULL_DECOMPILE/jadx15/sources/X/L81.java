package X;

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.primitive.textinput.TextInputView;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.placedetails.MetaAIPlaceDetailsRepository;
import dalvik.annotation.optimization.NeverInline;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L81 extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L81(L9P l9p, L9M l9m, int i) {
        super(2);
        this.$t = i;
        switch (i) {
            case 17:
            case 20:
            case 21:
            case 23:
            case 25:
            case 26:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
                this.A01 = l9m;
                this.A00 = l9p;
                break;
            case 18:
            case 19:
            case 22:
            case 24:
            case 27:
            default:
                this.A00 = l9p;
                this.A01 = l9m;
                break;
        }
    }

    public static Object A00(int i, Object obj, Object obj2, Object obj3) {
        int iA00;
        fum fumVar;
        Object objValueOf;
        switch (i) {
            case 35:
                L81 l81 = (L81) obj;
                if (001.A00(obj2) == 25) {
                    4de.A00.A03("AndroidVolumeChangeObserver", "Volume down click", (Throwable) null);
                    C1680L9w c1680L9w = (C1680L9w) l81.A00;
                    5zU r2 = c1680L9w.A01;
                    NIA niaA01 = NIA.A01(c1680L9w.A02, c1680L9w, null, 8);
                    1Eu r3 = 1Eu.A00;
                    1G9.A06(r3, niaA01, r2);
                    C4341MLm c4341MLm = (C4341MLm) l81.A01;
                    NIE.A06(c4341MLm, null, r3, c4341MLm.A07, 1);
                }
                return Unit.INSTANCE;
            case 36:
                return A05(obj3, obj2, obj);
            case 37:
                L81 l82 = (L81) obj;
                csz.A0n(obj2);
                csz.A0o(obj3);
                AbstractC1600L6t.A1X(l82.A00, obj3);
                ((6QX) l82.A01).A0E.invoke(obj2, obj3);
                return Unit.INSTANCE;
            case 38:
                return A07(obj3, obj2, obj);
            case 39:
                return A09(obj3, obj2, obj);
            case 40:
                return A04(obj3, obj2, obj);
            case 41:
                return A0C(obj3, obj2, obj);
            case 42:
                L81 l83 = (L81) obj;
                C5333Mmd c5333Mmd = (C5333Mmd) obj2;
                Throwable th = (Throwable) obj3;
                csz.A0q(c5333Mmd, 0);
                C1747LDa c1747LDa = (C1747LDa) l83.A01;
                MZt mZt = c1747LDa.A05;
                MZt mZt2 = (MZt) l83.A00;
                if (mZt == mZt2) {
                    c1747LDa.A0X = false;
                }
                mZt2.A00(c5333Mmd, th);
                return Unit.INSTANCE;
            case 43:
                return A0B(obj3, obj2, obj);
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                L81 l84 = (L81) obj;
                ViewGroup viewGroup = (ViewGroup) obj3;
                csz.A0n(obj2);
                csz.A0o(viewGroup);
                Object objA0k = Fv4.A0k(l84.A01);
                if (objA0k == null) {
                    throw 001.A0Q("Required value was null.");
                }
                View view = (View) objA0k;
                Object objA0k2 = Fv4.A0k(l84.A00);
                if (objA0k2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                cPm cpm = (cPm) objA0k2;
                viewGroup.addView(view);
                cpm.resume();
                return AbstractC1600L6t.A0a(C1664L9f.A03(cpm, viewGroup, 136));
            case 45:
                L81 l85 = (L81) obj;
                iA00 = 001.A00(obj2);
                csz.A0o(obj3);
                L82.A02((2Vu) l85.A00, 95);
                fumVar = ((C3184Loy) l85.A01).A0G;
                objValueOf = Integer.valueOf(iA00);
                fumVar.invoke(objValueOf, obj3);
                return Unit.INSTANCE;
            case 46:
                return A08(obj3, obj2, obj);
            case 47:
                L81 l86 = (L81) obj;
                iA00 = 001.A00(obj2);
                csz.A0o(obj3);
                L82.A02((2Vu) l86.A00, 103);
                fumVar = ((C3175Lop) l86.A01).A0C;
                objValueOf = Integer.valueOf(iA00);
                fumVar.invoke(objValueOf, obj3);
                return Unit.INSTANCE;
            case 48:
                return A02(obj);
            case 49:
                return A06(obj3, obj2, obj);
            case 50:
                csz.A0o(obj3);
                return Unit.INSTANCE;
            case 51:
                return A0A(obj3, obj2, obj);
            case 52:
                L81 l87 = (L81) obj;
                csz.A0o(obj3);
                fumVar = ((C3581LvO) l87.A01).A0H;
                if (fumVar != null) {
                    objValueOf = l87.A00;
                    fumVar.invoke(objValueOf, obj3);
                }
                return Unit.INSTANCE;
            default:
                return A01(i, obj3, obj2, obj);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:123:0x035e  */
    /* JADX WARN: Code duplicated, block: B:224:0x0501  */
    /* JADX WARN: Code duplicated, block: B:229:0x0510  */
    /* JADX WARN: Code duplicated, block: B:244:0x0537  */
    /* JADX WARN: Code duplicated, block: B:246:0x053e  */
    /* JADX WARN: Code duplicated, block: B:249:0x056c  */
    /* JADX WARN: Code duplicated, block: B:256:0x057a  */
    /* JADX WARN: Code duplicated, block: B:259:0x0588  */
    public static Object A01(int i, Object obj, Object obj2, Object obj3) throws 0Up {
        boolean z;
        boolean z2;
        boolean z3;
        NRJ nrj;
        ImagineGeneratedMedia imagineGeneratedMedia;
        C3944M5j c3944M5j;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        ImagineGeneratedMedia imagineGeneratedMedia3;
        String str;
        boolean z4;
        Object obj4;
        String str2;
        boolean z5;
        ImagineError.Unknown unknown;
        boolean z6;
        NRJ nrj2;
        Object value;
        C5169Mi8 c5169Mi8;
        ImagineGeneratedMedia imagineGeneratedMedia4;
        MCF mcf;
        ImagineGeneratedMedia imagineGeneratedMedia5;
        Function0 function0A02;
        dsy dsyVar;
        Integer num;
        int i2;
        Integer num2;
        String str3;
        switch (i) {
            case 53:
                L81 l81 = (L81) obj3;
                AbstractC4666MYo abstractC4666MYo = (AbstractC4666MYo) obj2;
                csz.A0n(abstractC4666MYo);
                C3575LvI c3575LvI = (C3575LvI) l81.A01;
                C3575LvI.A04((2Gk) l81.A00, c3575LvI.A02, abstractC4666MYo, c3575LvI, (C5110MhA) obj);
                return Unit.INSTANCE;
            case 54:
                L81 l82 = (L81) obj3;
                AbstractC4666MYo abstractC4666MYo2 = (AbstractC4666MYo) obj2;
                csz.A0n(abstractC4666MYo2);
                C3575LvI c3575LvI2 = (C3575LvI) l82.A01;
                C3575LvI.A04((2Gk) l82.A00, c3575LvI2.A02, abstractC4666MYo2, c3575LvI2, (C5110MhA) obj);
                return Unit.INSTANCE;
            case 55:
                L81 l83 = (L81) obj3;
                AbstractC4666MYo abstractC4666MYo3 = (AbstractC4666MYo) obj2;
                csz.A0n(abstractC4666MYo3);
                C3575LvI c3575LvI3 = (C3575LvI) l83.A01;
                C3575LvI.A04((65P) l83.A00, c3575LvI3.A02, abstractC4666MYo3, c3575LvI3, (C5110MhA) obj);
                return Unit.INSTANCE;
            case 56:
                L81 l84 = (L81) obj3;
                C3944M5j c3944M5j2 = (C3944M5j) obj2;
                C5104Mh4 c5104Mh4 = (C5104Mh4) obj;
                boolean zA1S = 18m.A1S(c3944M5j2, c5104Mh4);
                List list = c5104Mh4.A01;
                if (!list.isEmpty()) {
                    int i3 = c5104Mh4.A00;
                    boolean zA0p = 002.A0p(i3);
                    boolean zA1S2 = ANS.A1S(i3, AbstractC1600L6t.A0C(list, zA1S ? 1 : 0));
                    MCF mcf2 = null;
                    C5139Mhe c5139Mhe = (i3 < 0 || i3 >= list.size()) ? null : (C5139Mhe) list.get(i3);
                    ImagineError imagineError = ((C5139Mhe) QJb.A0z(list)).A00;
                    boolean z7 = true;
                    if (imagineError != null) {
                        z7 = false;
                        if (imagineError instanceof ImagineError.Unknown) {
                            ImagineError.Unknown unknown2 = (ImagineError.Unknown) imagineError;
                            str = unknown2.A00;
                            z4 = unknown2.A01;
                        } else {
                            str = null;
                            z4 = true;
                        }
                        C1745LCx c1745LCx = (C1745LCx) l84.A01;
                        C6556NMe c6556NMeA02 = C6556NMe.A02(c1745LCx, 140);
                        if (!z4) {
                            c6556NMeA02 = null;
                        }
                        c1745LCx.A04.A00(new C5105Mh5(str, c6556NMeA02));
                        c1745LCx.A03.A08();
                    }
                    MediaEditParams mediaEditParams = (MediaEditParams) l84.A00;
                    boolean zA1T = 001.A1T(mediaEditParams);
                    boolean z8 = z7 && (!zA1T || zA0p || ((C1745LCx.A06((C1745LCx) l84.A01) && i3 != 0) || ANR.A1Y(mediaEditParams.A0C) == zA1S));
                    C1745LCx c1745LCx2 = (C1745LCx) l84.A01;
                    if (zA1T) {
                        z = zA0p ? false : true;
                    }
                    c1745LCx2.A0N = z;
                    if (i3 == 0) {
                        z2 = C1745LCx.A01(c1745LCx2) != MHN.UPLOADED;
                    }
                    String str4 = (c5139Mhe == null || (imagineGeneratedMedia3 = c5139Mhe.A01) == null) ? "" : imagineGeneratedMedia3.A08;
                    if ((mediaEditParams != null ? mediaEditParams.A03 : null) == 0Rv.A01 && QJX.A19(str4)) {
                        z3 = true;
                        nrj = N2E.A00;
                    } else {
                        z3 = false;
                        if (z7 && list.size() == zA1S) {
                            nrj = c3944M5j2.A01;
                        } else {
                            nrj = N2F.A00;
                        }
                        if (csz.areEqual(c3944M5j2.A01, N2E.A00)) {
                            c1745LCx2.A08.ELv();
                        }
                        if (c5139Mhe != null) {
                            imagineGeneratedMedia = c5139Mhe.A01;
                        } else {
                            imagineGeneratedMedia = null;
                        }
                        AbstractC4271MIu abstractC4271MIu = (AbstractC4271MIu) c1745LCx2.A0E.getValue();
                        String str5 = c3944M5j2.A05;
                        NRK nrk = c3944M5j2.A03;
                        float f = c3944M5j2.A00;
                        List list2 = c3944M5j2.A06;
                        csz.A0h(abstractC4271MIu);
                        csz.A0i(nrj);
                        c3944M5j = new C3944M5j(nrj, abstractC4271MIu, nrk, imagineGeneratedMedia, str5, list2, f, zA0p, zA1S2, z8, z2);
                        if (c3944M5j.A02 instanceof C3937M5c) {
                            if (c5139Mhe != null && (imagineGeneratedMedia2 = c5139Mhe.A01) != null) {
                                mcf2 = imagineGeneratedMedia2.A00;
                            }
                            C1745LCx.A02(c1745LCx2, Boolean.valueOf(mcf2 != MCF.VIDEO || z3), null);
                        }
                        Dhg.A1K(c1745LCx2.A0F, (Object) null, c3944M5j);
                    }
                    if (z7) {
                        if (csz.areEqual(c3944M5j2.A01, N2E.A00)) {
                            c1745LCx2.A08.ELv();
                        }
                    }
                    if (c5139Mhe != null) {
                        imagineGeneratedMedia = c5139Mhe.A01;
                    } else {
                        imagineGeneratedMedia = null;
                    }
                    AbstractC4271MIu abstractC4271MIu2 = (AbstractC4271MIu) c1745LCx2.A0E.getValue();
                    String str6 = c3944M5j2.A05;
                    NRK nrk2 = c3944M5j2.A03;
                    float f2 = c3944M5j2.A00;
                    List list3 = c3944M5j2.A06;
                    csz.A0h(abstractC4271MIu2);
                    csz.A0i(nrj);
                    c3944M5j = new C3944M5j(nrj, abstractC4271MIu2, nrk2, imagineGeneratedMedia, str6, list3, f2, zA0p, zA1S2, z8, z2);
                    if (c3944M5j.A02 instanceof C3937M5c) {
                        if (c5139Mhe != null) {
                            mcf2 = imagineGeneratedMedia2.A00;
                        }
                        C1745LCx.A02(c1745LCx2, Boolean.valueOf(mcf2 != MCF.VIDEO || z3), null);
                    }
                    Dhg.A1K(c1745LCx2.A0F, (Object) null, c3944M5j);
                }
                return Unit.INSTANCE;
            case 57:
                csz.A0n(obj2);
                C2964LlQ c2964LlQ = (C2964LlQ) ((L81) obj3).A01;
                C5317MmK c5317MmK = c2964LlQ.A02;
                Function1 function1 = c2964LlQ.A03;
                ImagineGeneratedMedia imagineGeneratedMedia6 = c5317MmK.A03;
                if (obj2 instanceof M5S) {
                    if (imagineGeneratedMedia6 != null) {
                        obj4 = N3P.A00;
                        function1.invoke(obj4);
                    }
                } else if (obj2 instanceof M5P) {
                    if (imagineGeneratedMedia6 != null) {
                        obj4 = N3I.A00;
                        function1.invoke(obj4);
                    }
                } else if (!(obj2 instanceof M5L)) {
                    if (obj2 instanceof M5V) {
                        obj4 = N3Q.A00;
                        function1.invoke(obj4);
                    } else if (obj2 instanceof M5U) {
                        function1.invoke(N3O.A00);
                    }
                }
                return Unit.INSTANCE;
            case 58:
                L81 l85 = (L81) obj3;
                AbstractC4666MYo abstractC4666MYo4 = (AbstractC4666MYo) obj2;
                csz.A0n(abstractC4666MYo4);
                C3400LsS c3400LsS = (C3400LsS) l85.A01;
                C3400LsS.A03((2Gk) l85.A00, c3400LsS.A01, abstractC4666MYo4, c3400LsS);
                return Unit.INSTANCE;
            case 59:
                L81 l86 = (L81) obj3;
                AbstractC4666MYo abstractC4666MYo5 = (AbstractC4666MYo) obj2;
                csz.A0n(abstractC4666MYo5);
                C3400LsS c3400LsS2 = (C3400LsS) l86.A01;
                C3400LsS.A03((65P) l86.A00, c3400LsS2.A01, abstractC4666MYo5, c3400LsS2);
                return Unit.INSTANCE;
            case 60:
                L81 l87 = (L81) obj3;
                C5169Mi8 c5169Mi9 = (C5169Mi8) obj2;
                C5104Mh4 c5104Mh5 = (C5104Mh4) obj;
                boolean zA1Q = 18m.A1Q(c5169Mi9, c5104Mh5);
                List list4 = c5104Mh5.A01;
                if (!list4.isEmpty()) {
                    int i4 = c5104Mh5.A00;
                    boolean zA0p2 = 002.A0p(i4);
                    boolean zA1S3 = ANS.A1S(i4, AbstractC1600L6t.A0C(list4, zA1Q ? 1 : 0));
                    C5139Mhe c5139Mhe2 = (i4 < 0 || i4 >= list4.size()) ? null : (C5139Mhe) list4.get(i4);
                    ImagineError imagineError2 = ((C5139Mhe) QJb.A0z(list4)).A00;
                    boolean zA1U = 001.A1U(imagineError2);
                    boolean z9 = c5169Mi9.A02 instanceof C6102N2c;
                    LCo lCo = (LCo) l87.A01;
                    InterfaceC6751NTv interfaceC6751NTv = z9 ? (InterfaceC6751NTv) lCo.A0A.invoke() : lCo.A07;
                    if (zA1U && csz.areEqual(c5169Mi9.A01, N2E.A00)) {
                        interfaceC6751NTv.ELv();
                    } else if ((imagineError2 instanceof ImagineError.QuotaExhausted) && interfaceC6751NTv != C5006MfF.A00) {
                        interfaceC6751NTv.Ez1();
                        lCo.A04.A08();
                    } else if (!zA1U) {
                        if (!(imagineError2 instanceof ImagineError.Unknown) || (unknown = (ImagineError.Unknown) imagineError2) == null) {
                            str2 = null;
                            z5 = true;
                        } else {
                            str2 = unknown.A00;
                            z5 = unknown.A01;
                        }
                        C6558NMg c6558NMgA02 = C6558NMg.A02(lCo, 27);
                        if (!z5) {
                            c6558NMgA02 = null;
                        }
                        lCo.A06.A01(new C5108Mh8(str2, c6558NMgA02));
                        lCo.A04.A08();
                    }
                    MediaEditParams mediaEditParams2 = (MediaEditParams) l87.A00;
                    boolean z10 = zA1U && (!001.A1T(mediaEditParams2) || zA0p2 || (LCo.A00(lCo) && i4 != 0));
                    if (i4 == 0) {
                        z6 = MTR.A00(lCo.A05) != MHN.UPLOADED;
                    }
                    String str7 = (c5139Mhe2 == null || (imagineGeneratedMedia5 = c5139Mhe2.A01) == null) ? "" : imagineGeneratedMedia5.A08;
                    if ((mediaEditParams2 != null ? mediaEditParams2.A03 : null) == 0Rv.A01 && QJX.A19(str7)) {
                        nrj2 = N2E.A00;
                    } else {
                        nrj2 = (zA1U && list4.size() == zA1Q) ? c5169Mi9.A01 : N2F.A00;
                    }
                    Yoq yoq = lCo.A0E;
                    do {
                        value = yoq.getValue();
                        c5169Mi8 = (C5169Mi8) value;
                        if (c5139Mhe2 != null) {
                            imagineGeneratedMedia4 = c5139Mhe2.A01;
                            if (imagineGeneratedMedia4 != null) {
                                mcf = imagineGeneratedMedia4.A00;
                            }
                        } else {
                            imagineGeneratedMedia4 = null;
                        }
                        mcf = null;
                    } while (!yoq.AYl(value, C5169Mi8.A01(nrj2, null, c5169Mi8, imagineGeneratedMedia4, null, null, null, 0.0f, 1572380, zA0p2, zA1S3, z10, z6, false, 001.A1W(mcf, MCF.IMAGE))));
                    lCo.A0B.invoke(c5139Mhe2 != null ? c5139Mhe2.A01 : null);
                }
                return Unit.INSTANCE;
            case 61:
                L81 l88 = (L81) obj3;
                View view = (View) obj;
                csz.A0n(obj2);
                csz.A0o(view);
                2Gk r6 = (2Gk) l88.A00;
                C3659Lwf c3659Lwf = (C3659Lwf) l88.A01;
                float fA00 = Fv3.A00(r6, c3659Lwf.A02);
                float[] fArr = new float[8];
                int i5 = 0;
                do {
                    fArr[i5] = fA00;
                    i5++;
                } while (i5 < 8);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                shapeDrawable.getPaint().setColor(AbstractC5346Mmq.A06(r6, c3659Lwf.A04, null));
                view.setBackground(shapeDrawable);
                function0A02 = C6558NMg.A02(view, 87);
                return AbstractC1600L6t.A0a(function0A02);
            case 62:
                L81 l89 = (L81) obj3;
                dsyVar = (dsz) obj;
                boolean zA1Q2 = 18m.A1Q(obj2, dsyVar);
                C3682Lx2 c3682Lx2 = (C3682Lx2) l89.A01;
                AbstractC4520MSx abstractC4520MSx = c3682Lx2.A01;
                boolean z11 = c3682Lx2.A03;
                csz.A0q(abstractC4520MSx, 0);
                Boolean boolValueOf = Boolean.valueOf(z11);
                if (abstractC4520MSx.equals(C3910M4a.A00)) {
                    num = 0Rv.A01;
                } else if (abstractC4520MSx.equals(M4Z.A00) || AbstractC4520MSx.A00(abstractC4520MSx)) {
                    num = 0Rv.A0C;
                } else if (abstractC4520MSx.equals(C3913M4d.A00)) {
                    num = 0Rv.A0j;
                } else if (abstractC4520MSx.equals(C3912M4c.A00)) {
                    num = 0Rv.A0Y;
                } else {
                    if (abstractC4520MSx instanceof C3914M4e) {
                        if (18m.A1V(boolValueOf, zA1Q2)) {
                            num = 0Rv.A0N;
                        }
                    } else if (!(abstractC4520MSx instanceof M4Y)) {
                        throw 18k.A1A();
                    }
                    num = 0Rv.A0u;
                }
                dsyVar.A0M(num);
                dsyVar.setKeepScreenOn(zA1Q2);
                NRA nra = (NRA) l89.A00;
                if (nra instanceof N1D) {
                    N1D n1d = (N1D) nra;
                    float f3 = c3682Lx2.A01 instanceof C3911M4b ? n1d.A01 : n1d.A00;
                    float f4 = ((dsz) dsyVar).A1s;
                    float fMin = Math.min(Math.max((f3 - f4) / (((dsz) dsyVar).A1r - f4), 0.0f), 1.0f);
                    List list5 = ((dsz) dsyVar).A23;
                    if (list5.size() >= ((dsz) dsyVar).A21) {
                        list5.remove(18k.A0C(list5));
                    }
                    list5.add(0, Float.valueOf(fMin));
                    Iterator it = list5.iterator();
                    float fA02 = 0.0f;
                    while (it.hasNext()) {
                        fA02 += 18k.A02(it.next());
                    }
                    float fMax = Math.max(fMin - Math.min(Math.max(fA02 / list5.size(), 0.0f), 1.0f), 0.0f);
                    ((dsz) dsyVar).A0K = fMax;
                    ((dsz) dsyVar).A0J = Math.min(Math.max(fMin + (fMax * 6.0f), 0.0f), 1.0f);
                    dsyVar.A0K();
                }
                i2 = 148;
                function0A02 = C6563NMl.A03(dsyVar, i2);
                return AbstractC1600L6t.A0a(function0A02);
            case 63:
                L81 l810 = (L81) obj3;
                dsyVar = (dsy) obj;
                boolean zA1S4 = 18m.A1S(obj2, dsyVar);
                C3684Lx4 c3684Lx4 = (C3684Lx4) l810.A01;
                Fuk fuk = C3684Lx4.A05;
                AbstractC4520MSx abstractC4520MSx2 = c3684Lx4.A02;
                csz.A0n(abstractC4520MSx2);
                if (abstractC4520MSx2.equals(C3910M4a.A00)) {
                    num2 = 0Rv.A00;
                } else if (abstractC4520MSx2.equals(M4Z.A00) || AbstractC4520MSx.A00(abstractC4520MSx2)) {
                    num2 = 0Rv.A01;
                } else if (abstractC4520MSx2.equals(C3913M4d.A00)) {
                    num2 = 0Rv.A0N;
                } else if (abstractC4520MSx2.equals(C3912M4c.A00)) {
                    num2 = 0Rv.A0C;
                } else {
                    if (!(abstractC4520MSx2 instanceof C3914M4e) && !(abstractC4520MSx2 instanceof M4Y)) {
                        throw 18k.A1A();
                    }
                    num2 = 0Rv.A0Y;
                }
                dsyVar.A02 = 0.0f;
                dsyVar.A00 = 0.0f;
                dsyVar.A07 = 001.A1W(num2, 0Rv.A00);
                dsyVar.A08 = 001.A1W(num2, 0Rv.A01);
                dsyVar.A09 = 001.A1W(num2, 0Rv.A0C);
                dsyVar.A0A = num2 == 0Rv.A0N;
                dsyVar.setKeepScreenOn(zA1S4);
                dsyVar.A01 = 1Zw.A02(c3684Lx4.A00);
                dsyVar.A0K();
                float fA05 = AbstractC1602L6v.A05((1PX) l810.A00);
                if (dsyVar.A09) {
                    dsyVar.A00 = fA05;
                } else {
                    dsyVar.A02 = fA05;
                }
                dsyVar.A0K();
                i2 = 151;
                function0A02 = C6563NMl.A03(dsyVar, i2);
                return AbstractC1600L6t.A0a(function0A02);
            case 64:
                L81 l811 = (L81) obj3;
                Fv3.A1R((2Vu) l811.A00, 001.A00(obj2));
                if (obj != null) {
                    Fv3.A1Y(l811.A01, obj);
                }
                return Unit.INSTANCE;
            case 65:
                L81 l812 = (L81) obj3;
                List list6 = (List) obj2;
                fum fumVar = (fum) obj;
                csz.A0n(list6);
                csz.A0o(fumVar);
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) l812.A01;
                C6403NEb c6403NEb = (C6403NEb) l812.A00;
                if (c6403NEb != null) {
                    str3 = c6403NEb.A0K;
                    if (str3 == null) {
                        str3 = c6403NEb.A0M;
                    }
                } else {
                    str3 = null;
                }
                MetaAIPlaceDetailsRepository.A01(interfaceC6707NSb, str3, list6, fumVar);
                return Unit.INSTANCE;
            case 66:
                L81 l813 = (L81) obj3;
                String str8 = (String) obj2;
                int iA00 = 001.A00(obj);
                csz.A0n(str8);
                AoM aoMA00 = AoL.A00(C3585LvS.A03);
                aoMA00.A08("planner_list");
                AbstractC4953MeN.A00(aoMA00, iA00);
                aoMA00.A09("url", str8);
                AbstractC5256Mki.A03(aoMA00, l813.A00);
                Dhg.A1N(str8, ((C3585LvS) l813.A01).A01, iA00);
                return Unit.INSTANCE;
            case 67:
                L81 l814 = (L81) obj3;
                int iA01 = 001.A00(obj);
                csz.A0n(obj2);
                AoM aoMA01 = AoL.A00(C3365Lrt.A05);
                AbstractC4953MeN.A01(aoMA01, "source");
                AbstractC4953MeN.A00(aoMA01, iA01);
                AbstractC5256Mki.A03(aoMA01, l814.A00);
                Dhg.A1N(obj2, ((C3365Lrt) l814.A01).A03, iA01);
                return Unit.INSTANCE;
            case 68:
                L81 l815 = (L81) obj3;
                int iA02 = 001.A00(obj);
                csz.A0n(obj2);
                AoM aoMA02 = AoL.A00(C3365Lrt.A05);
                AbstractC4953MeN.A01(aoMA02, "source");
                AbstractC4953MeN.A00(aoMA02, iA02);
                AbstractC5256Mki.A02(aoMA02, l815.A00);
                aoMA02.A03();
                Dhg.A1N(obj2, ((C3365Lrt) l815.A01).A03, iA02);
                return Unit.INSTANCE;
            case 69:
                return A03(obj, obj2, obj3);
            case 70:
                L81 l816 = (L81) obj3;
                M29 m29 = (M29) obj;
                csz.A0n(obj2);
                csz.A0o(m29);
                ComponentTree componentTree = (ComponentTree) Fv3.A0w(l816.A00);
                csz.A0n(componentTree);
                if (((LithoView) m29.A00.getValue()).A01 != componentTree) {
                    ((LithoView) m29.A00.getValue()).A13(componentTree);
                }
                m29.A02(((C3647LwT) l816.A01).A02);
                function0A02 = C6562NMk.A04(m29, 33);
                return AbstractC1600L6t.A0a(function0A02);
            default:
                return null;
        }
    }

    public static Object A02(Object obj) {
        ClipboardManager clipboardManager;
        L81 l81 = (L81) obj;
        C4023M8u c4023M8u = (C4023M8u) l81.A01;
        Object systemService = ((MmD) c4023M8u).A00.getSystemService("clipboard");
        if ((systemService instanceof ClipboardManager) && (clipboardManager = (ClipboardManager) systemService) != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("code text", ((N5F) ((InterfaceC6685NRf) l81.A00)).A00));
        }
        Iterator itA0i = Fv9.A0i(Hq8.class, c4023M8u.A01.A01.A03);
        while (itA0i.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA0i);
            5wd r0 = Fv3.A15(entryA1A);
            Object value = entryA1A.getValue();
            if (Fv4.A1b(Hq8.class, r0)) {
                Fxr fxr = (Hq8) (value instanceof Hq8 ? value : null);
                if (fxr == null) {
                    break;
                }
                fxr.A00(0, 58, "rich_response_code_copy");
                break;
            }
        }
        return Unit.INSTANCE;
    }

    public static Object A03(Object obj, Object obj2, Object obj3) {
        Object obj4;
        L81 l81 = (L81) obj3;
        65P r7 = (65P) obj2;
        int iA00 = 001.A00(obj);
        csz.A0q(r7, 0);
        1Rt r4 = Fv3.A0T();
        MGX mgx = MGX.A1Y;
        1Rt r11 = 2H1.A0s(r4, AbstractC5346Mmq.A0K(r7, mgx), AbstractC5346Mmq.A0K(r7, MGX.A1f), AbstractC5346Mmq.A0K(r7, mgx));
        C3172Lom c3172Lom = (C3172Lom) l81.A01;
        List list = (List) l81.A00;
        ArrayList arrayListA0z = 001.A0z();
        if (iA00 != Integer.MAX_VALUE) {
            Number number = (Number) QJb.A13(list, iA00);
            if (number != null) {
                int iIntValue = number.intValue();
                MPU mpu = (MPU) c3172Lom.A04.A02.get(iIntValue);
                Integer num = (Integer) c3172Lom.A02.A04.get(number);
                C6403NEb c6403NEb = c3172Lom.A03;
                InterfaceC6707NSb interfaceC6707NSb = c3172Lom.A01;
                C5309Mm7 c5309Mm7 = c3172Lom.A0D;
                fum fumVar = c3172Lom.A0C;
                csz.A0q(mpu, 0);
                csz.A0g(c6403NEb);
                4HX.A1N(interfaceC6707NSb, c5309Mm7, fumVar);
                C3063Ln1 c3063Ln1 = new C3063Ln1();
                c3063Ln1.A03 = mpu;
                c3063Ln1.A00 = iIntValue;
                c3063Ln1.A04 = num;
                c3063Ln1.A02 = c6403NEb;
                c3063Ln1.A01 = interfaceC6707NSb;
                c3063Ln1.A06 = c5309Mm7;
                c3063Ln1.A05 = fumVar;
                obj4 = c3063Ln1;
            }
            return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        N5W n5w = c3172Lom.A04;
        69K r5 = c3172Lom.A02;
        C6403NEb c6403NEb2 = c3172Lom.A03;
        InterfaceC6707NSb interfaceC6707NSb2 = c3172Lom.A01;
        C5309Mm7 c5309Mm8 = c3172Lom.A0D;
        boolean z = c3172Lom.A0E;
        Function1 function1 = c3172Lom.A0A;
        csz.A0q(n5w, 0);
        Fv8.A1R(r5, list, c6403NEb2, interfaceC6707NSb2, c5309Mm8);
        csz.A0k(function1);
        C3094LnW c3094LnW = new C3094LnW();
        c3094LnW.A03 = n5w;
        c3094LnW.A01 = r5;
        c3094LnW.A04 = list;
        c3094LnW.A02 = c6403NEb2;
        c3094LnW.A00 = interfaceC6707NSb2;
        c3094LnW.A06 = c5309Mm8;
        c3094LnW.A07 = z;
        c3094LnW.A05 = function1;
        obj4 = c3094LnW;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(obj4);
        return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9 A[PHI: r4
      0x00e9: PHI (r4v6 int) = (r4v5 int), (r4v8 int) binds: [B:36:0x00e1, B:38:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x0162 A[PHI: r5
      0x0162: PHI (r5v3 int) = (r5v2 int), (r5v5 int) binds: [B:50:0x015a, B:52:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
    public static Object A04(Object obj, Object obj2, Object obj3) throws 0Up {
        1Rt r6;
        C3121Lnx c3121LnxA00;
        int i;
        int i2;
        L81 l81 = (L81) obj3;
        2Gk r3 = (2Gk) obj2;
        long j = ((2Zc) obj).A00;
        csz.A0q(r3, 0);
        r3.A08(511981875);
        try {
            C3399LsR c3399LsR = (C3399LsR) l81.A01;
            int[] iArr = (int[]) C1664L9f.A02(r3, c3399LsR, new Object[]{c3399LsR.A02, Integer.valueOf(c3399LsR.A01), c3399LsR.A06, c3399LsR.A04, c3399LsR.A05}, 96);
            r3.A07();
            int length = iArr.length;
            int iA04 = length == 0 ? 0 : 1Zw.A04(c3399LsR.A00, 0, length - 1);
            int iA01 = 2Zc.A01(j);
            int size = c3399LsR.A06.size();
            EnumC4076MAw enumC4076MAw = c3399LsR.A05;
            Context context = r3.A0D.A0B;
            int iA00 = iA01 - (0AL.A00(context, 20.0f) * 2);
            EnumC4076MAw enumC4076MAw2 = EnumC4076MAw.CENTERED;
            if (enumC4076MAw == enumC4076MAw2) {
                iA00 -= (size - 1) * 0AL.A00(context, 8.0f);
            }
            int[] iArr2 = null;
            EnumC4076MAw enumC4076MAw3 = c3399LsR.A05;
            csz.A0q(enumC4076MAw3, 2);
            int i3 = 0;
            for (int i4 : iArr) {
                i3 += i4;
            }
            Integer num = i3 > iA00 ? 0Rv.A01 : enumC4076MAw3 == enumC4076MAw2 ? 0Rv.A0C : 0Rv.A00;
            if (num == 0Rv.A00) {
                int i5 = length;
                if (length < 1) {
                    i5 = 1;
                }
                int iA03 = C3399LsR.A03(iArr, iA00, iA00 / i5);
                iArr2 = new int[length];
                for (int i6 = 0; i6 < length; i6++) {
                    int i7 = iArr[i6];
                    if (i7 < iA03) {
                        i7 = iA03;
                    }
                    iArr2[i6] = i7;
                }
            }
            H2J h2j = (H2J) l81.A00;
            C6626NOx c6626NOx = new C6626NOx(iA01, 3, h2j, c3399LsR);
            1G5 r7 = 7Br.A1D();
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                r6 = 1Rt.A02;
                r7.element = 2H1.A02(r6);
                int iA02 = 0AL.A00(context, 20.0f);
                for (int i8 = 0; i8 < iA04; i8++) {
                    iA02 += iArr[i8];
                }
                int i9 = iA02 - 64;
                if (iArr[iA04] + iA02 < iA01) {
                    i9 = 0;
                }
                c3121LnxA00 = AP1.A00(r3, r6, h2j, (9B0) null, new NNP(iA04, 2, c3399LsR, iArr2, r7, c6626NOx), (Function3) null, 1, 0, Fv5.A06(i9), false, false, false);
            } else if (iIntValue == 2) {
                2JR r25 = 2JR.A03;
                r6 = 1Rt.A02;
                1Rt r19 = 2H1.A02(r6);
                ArrayList arrayListA0z = 001.A0z();
                FbUserSession fbUserSession = c3399LsR.A02;
                NTT ntt = c3399LsR.A04;
                int i10 = c3399LsR.A01;
                List list = c3399LsR.A06;
                EnumC4076MAw enumC4076MAw4 = c3399LsR.A05;
                int i11 = 12;
                if (enumC4076MAw4 != EnumC4076MAw.EVEN_WIDTH) {
                    i11 = 16;
                    i = enumC4076MAw4 != enumC4076MAw2 ? 0 : 8;
                }
                2LP r2 = new 2LP((1PS) null, (Function0) null, C1612L7f.A03(c6626NOx, 25));
                1Rt r0 = (1Rt) r7.element;
                if (r0 == null) {
                    r0 = r6;
                }
                18m.A1A(fbUserSession, ntt, list);
                C3121Lnx c3121Lnx = new C3121Lnx();
                c3121Lnx.A04 = fbUserSession;
                c3121Lnx.A07 = ntt;
                c3121Lnx.A08 = list;
                c3121Lnx.A00 = iA04;
                c3121Lnx.A02 = i10;
                c3121Lnx.A03 = i11;
                c3121Lnx.A09 = iArr2;
                c3121Lnx.A01 = i;
                c3121Lnx.A05 = r2;
                c3121Lnx.A06 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3121Lnx);
                c3121LnxA00 = new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r25, (5tT) null, (String) null, arrayListA0z, false);
            } else {
                if (iIntValue != 0) {
                    throw 18k.A1A();
                }
                r6 = 1Rt.A02;
                r7.element = 2H1.A02(r6);
                FbUserSession fbUserSession2 = c3399LsR.A02;
                NTT ntt2 = c3399LsR.A04;
                int i12 = c3399LsR.A01;
                List list2 = c3399LsR.A06;
                EnumC4076MAw enumC4076MAw5 = c3399LsR.A05;
                int i13 = 12;
                if (enumC4076MAw5 != EnumC4076MAw.EVEN_WIDTH) {
                    i13 = 16;
                    i2 = enumC4076MAw5 != enumC4076MAw2 ? 0 : 8;
                }
                2LP r4 = new 2LP((1PS) null, (Function0) null, C1612L7f.A03(c6626NOx, 26));
                1Rt r1 = (1Rt) r7.element;
                if (r1 == null) {
                    r1 = r6;
                }
                18m.A1A(fbUserSession2, ntt2, list2);
                c3121LnxA00 = new C3121Lnx();
                c3121LnxA00.A04 = fbUserSession2;
                c3121LnxA00.A07 = ntt2;
                c3121LnxA00.A08 = list2;
                c3121LnxA00.A00 = iA04;
                c3121LnxA00.A02 = i12;
                c3121LnxA00.A03 = i13;
                c3121LnxA00.A09 = iArr2;
                c3121LnxA00.A01 = i2;
                c3121LnxA00.A05 = r4;
                c3121LnxA00.A06 = r1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            return new 2JV(Fv6.A0J(r6, c3399LsR.A05 == EnumC4076MAw.EVEN_WIDTH ? 48.0f : 56.0f), (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3121LnxA00), false);
        } catch (Throwable th) {
            r3.A07();
            throw th;
        }
    }

    public static Object A05(Object obj, Object obj2, Object obj3) {
        LAQ laq;
        ValueAnimator valueAnimator;
        L81 l81 = (L81) obj3;
        M28 m28 = (M28) obj;
        csz.A0n(obj2);
        csz.A0o(m28);
        ComponentTree componentTree = (ComponentTree) Fv3.A0w(l81.A00);
        csz.A0n(componentTree);
        LithoView lithoView = (LithoView) m28.A00.getValue();
        if (lithoView.A01 != componentTree) {
            lithoView.A13(componentTree);
        }
        m28.A02(((C3681Lx1) l81.A01).A00);
        if (m28.isAttachedToWindow() && (valueAnimator = (laq = m28.A02).A00) != null && !valueAnimator.isStarted() && laq.getCallback() != null) {
            0Hq.A00(laq.A00);
        }
        return AbstractC1600L6t.A0a(L7G.A03(m28, 49));
    }

    public static Object A06(Object obj, Object obj2, Object obj3) {
        java.util.Map mapA0N;
        L81 l81 = (L81) obj3;
        2Gk r7 = (2Gk) obj2;
        1Rt r12 = (1Rt) obj;
        boolean zA1Q = 18m.A1Q(r7, r12);
        1S9 r13 = 1S9.A06(C3385LsD.A06);
        List list = (List) l81.A00;
        C3385LsD c3385LsD = (C3385LsD) l81.A01;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0n = 001.A0n(it);
            1PS r1 = r7.A0D;
            8f2 r3 = 8f0.A05(r1);
            r3.A28("EmbeddedScreensStepArtifactsComponent");
            r3.A0f(60.0f);
            r3.A0S(60.0f);
            r3.A0R(0.0f);
            2Qr r8 = HqC.A0K();
            1PW r2 = r1.A0E;
            Fv3.A1M(r8, r2.A03(c3385LsD.A00));
            if (c3385LsD.A05) {
                r8.A0K = new 4u6(r2.A03(1.0f), 0.0f, AbstractC5253Mkf.A03(r7) ? 452984831 : AbstractC5346Mmq.A05(r7, MGY.A28), zA1Q);
            }
            ANS.A1A(r3, r8);
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(strA0n);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            C6403NEb c6403NEb = c3385LsD.A02;
            if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
                mapA0N = 4NS.A0N();
            }
            Fv4.A0y(uriA04, r3, mapA0N);
            Fv7.A1I(r3, arrayListA0z);
        }
        return new 2JV(r12, r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x009f  */
    /* JADX WARN: Code duplicated, block: B:6:0x0036 A[PHI: r9
      0x0036: PHI (r9v3 int) = (r9v1 int), (r9v4 int) binds: [B:14:0x009d, B:5:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    public static Object A07(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        L81 l81 = (L81) obj3;
        2Gk r8 = (2Gk) obj2;
        long j = ((2Zc) obj).A00;
        csz.A0q(r8, 0);
        1Nv r9 = new 1Nv();
        C3049Lmn c3049Lmn = (C3049Lmn) l81.A01;
        1Jx r0 = c3049Lmn.A03;
        1PS r5 = r8.A0D;
        AbstractC1602L6v.A1J(r0, r5, r9);
        int iA02 = Fv5.A02(r8, c3049Lmn.A00);
        boolean z = c3049Lmn.A06;
        int i3 = c3049Lmn.A02;
        if (z) {
            i = r9.A00;
            if ((i3 - i) - iA02 >= 0) {
                i2 = (i3 - i) - iA02;
            } else {
                i2 = i3 + c3049Lmn.A01 + iA02;
            }
        } else {
            int i4 = i3 + c3049Lmn.A01;
            i = r9.A00;
            if (i4 + i + iA02 <= 2Zc.A00(j)) {
                i2 = i3 + c3049Lmn.A01 + iA02;
            } else {
                i2 = (i3 - i) - iA02;
            }
        }
        20X r10 = 1Rt.A02;
        1Rt r6 = 2QL.A0C(4bK.A01(r5, r10, Fv2.A00(72)), AbstractC1600L6t.A0Z(i2));
        Number number = (Number) l81.A00;
        1Rt r1 = r6.A00(number != null ? 2QL.A0D(2QL.A06(r10), Fv4.A0d(number.intValue())) : 2QL.A04(r10));
        ArrayList arrayListA0z = 001.A0z();
        2Ib r2 = 2IW.A00(r5);
        2Ii.A00(r2, r1);
        r2.A24(c3049Lmn.A03);
        Fv4.A1L(r2, arrayListA0z);
        return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static Object A08(Object obj, Object obj2, Object obj3) {
        Object obj4;
        MGY mgy;
        L81 l81 = (L81) obj3;
        MYH myh = (MYH) obj;
        boolean zA1U = 18m.A1U(obj2, myh);
        if (myh instanceof M4Q) {
            Iterator it = ((C5153Mhs) l81.A00).A07.iterator();
            while (it.hasNext() && !((MYH) it.next()).A00.equals(myh.A00)) {
            }
            M4Q m4q = (M4Q) myh;
            C3174Loo c3174Loo = (C3174Loo) l81.A01;
            C1612L7f c1612L7fA03 = C1612L7f.A03(c3174Loo, 88);
            int i = 2132018719;
            if (c3174Loo.A06 == MBW.AI_HOME_IG) {
                i = 2132018709;
                mgy = MGY.A1y;
            } else {
                mgy = MGY.A2p;
            }
            C4731Maj c4731Maj = c3174Loo.A04;
            20X r0 = 1Rt.A02;
            csz.A0j(c4731Maj);
            C3019LmJ c3019LmJ = new C3019LmJ();
            c3019LmJ.A03 = m4q;
            c3019LmJ.A05 = c1612L7fA03;
            c3019LmJ.A00 = i;
            c3019LmJ.A04 = mgy;
            c3019LmJ.A01 = r0;
            c3019LmJ.A02 = c4731Maj;
            obj4 = c3019LmJ;
        } else {
            if (!(myh instanceof M4P)) {
                return Fv8.A0a(2H1.A09(Fv3.A0T(), 2J6.A09()), zA1U);
            }
            M4P m4p = (M4P) myh;
            C3174Loo c3174Loo2 = (C3174Loo) l81.A01;
            C1612L7f c1612L7fA04 = C1612L7f.A03(c3174Loo2, 89);
            boolean z = c3174Loo2.A06 != MBW.AI_HOME_IG;
            csz.A0q(m4p, zA1U ? 1 : 0);
            C2792Lie c2792Lie = new C2792Lie();
            c2792Lie.A00 = m4p;
            c2792Lie.A01 = c1612L7fA04;
            c2792Lie.A02 = z;
            obj4 = c2792Lie;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return obj4;
    }

    public static Object A09(Object obj, Object obj2, Object obj3) {
        L81 l81 = (L81) obj3;
        C2393LbG c2393LbG = (C2393LbG) obj;
        csz.A0n(obj2);
        csz.A0o(c2393LbG);
        C3179Lot c3179Lot = (C3179Lot) l81.A01;
        FbUserSession fbUserSession = c3179Lot.A06;
        Reactor reactor = c2393LbG.A01;
        boolean z = reactor.A05;
        NTT ntt = c3179Lot.A0D;
        Context context = (Context) l81.A00;
        int iC0w = ntt.C0w(context);
        int iC0x = c3179Lot.A0D.C0x(context);
        Reaction reaction = c2393LbG.A00;
        int i = c3179Lot.A00;
        int i2 = c3179Lot.A01;
        int i3 = c3179Lot.A02;
        String str = reactor.A03;
        String str2 = reactor.A02;
        String str3 = reactor.A04;
        int i4 = c3179Lot.A03;
        Typeface typeface = c3179Lot.A04;
        NTU ntu = c3179Lot.A0E;
        boolean z2 = c3179Lot.A0H;
        String str4 = reactor.A01;
        CallerContext callerContext = C3483Ltn.A0G;
        4HX.A1O(fbUserSession, reaction, str);
        csz.A0h(str2);
        csz.A0i(str3);
        C3483Ltn c3483Ltn = new C3483Ltn();
        c3483Ltn.A07 = fbUserSession;
        c3483Ltn.A0F = z;
        c3483Ltn.A08 = reaction;
        c3483Ltn.A0B = str;
        c3483Ltn.A0C = str2;
        c3483Ltn.A0D = str3;
        c3483Ltn.A00 = i;
        c3483Ltn.A01 = i2;
        c3483Ltn.A04 = i3;
        c3483Ltn.A05 = i4;
        c3483Ltn.A02 = iC0w;
        c3483Ltn.A03 = iC0x;
        c3483Ltn.A06 = typeface;
        c3483Ltn.A09 = ntu;
        c3483Ltn.A0E = z2;
        c3483Ltn.A0A = str4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3483Ltn;
    }

    public static Object A0A(Object obj, Object obj2, Object obj3) {
        L81 l81 = (L81) obj3;
        MPx mPx = (MPx) obj2;
        int iA0C = Dhh.A0C(obj, mPx);
        C3283LqZ c3283LqZ = (C3283LqZ) l81.A01;
        C4447MPw c4447MPw = (C4447MPw) l81.A00;
        if (c4447MPw == null) {
            throw 001.A0P();
        }
        String str = c4447MPw.A06;
        String str2 = mPx.A06;
        if (str2 == null) {
            str2 = mPx.A00;
        }
        CanvasCreationViewModel canvasCreationViewModel = c3283LqZ.A01;
        csz.A0o(str2);
        C6085N1j c6085N1j = (C6085N1j) canvasCreationViewModel.A02;
        java.util.Map mapA00 = C6085N1j.A00(c6085N1j);
        mapA00.put("suggestion_section", str);
        AbstractC1601L6u.A1W("suggestion_type", "tile", str2, mapA00);
        AbstractC1603L6w.A1R(str2, mapA00, iA0C);
        C6085N1j.A04(c6085N1j, "suggestion_tile_impression", false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public static Object A0B(Object obj, Object obj2, Object obj3) {
        String strA0I;
        L81 l81 = (L81) obj3;
        int iA00 = 001.A00(obj2);
        Number number = (Number) obj;
        C5221Mk0 c5221Mk0 = (C5221Mk0) l81.A00;
        if (iA00 < 0 || iA00 >= 10001) {
            strA0I = 2ZT.A0I((2Gk) l81.A01, 2132019182);
        } else {
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(iA00, 2);
            csz.A0a(bigDecimalValueOf);
            strA0I = c5221Mk0.A01(bigDecimalValueOf);
            if (strA0I == null) {
                strA0I = 2ZT.A0I((2Gk) l81.A01, 2132019182);
            }
        }
        2Gk r4 = (2Gk) l81.A01;
        if (number == null) {
            return 2ZT.A0J(r4, strA0I, 2132019174);
        }
        int iIntValue = number.intValue();
        return 2ZT.A0L(r4, new Object[]{strA0I, C5221Mk0.A00(c5221Mk0, iIntValue)}, 2131886112, iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0037  */
    public static Object A0C(Object obj, Object obj2, Object obj3) {
        boolean z;
        L81 l81 = (L81) obj3;
        LCK lck = (LCK) obj;
        csz.A0n(obj2);
        csz.A0o(lck);
        MQQ mqq = (MQQ) l81.A00;
        lck.A01 = mqq;
        C3664Lwk c3664Lwk = (C3664Lwk) l81.A01;
        lck.A00 = mqq.A01(c3664Lwk.A03);
        lck.setMax(1000000);
        lck.setProgress(mqq.A00(lck.A00));
        if (c3664Lwk.A07) {
            z = c3664Lwk.A00 > c3664Lwk.A01;
        }
        lck.setEnabled(z);
        lck.A03 = c3664Lwk.A06;
        lck.A01();
        lck.A02 = c3664Lwk.A05;
        lck.setOnSeekBarChangeListener(new C5465MqK(lck, mqq));
        return AbstractC1600L6t.A0a(L7G.A03(lck, 92));
    }

    public static Object A0D(Object obj, Object obj2, Object obj3) {
        8er c3642LwO;
        float f;
        L81 l81 = (L81) obj;
        8em r4 = (8em) obj2;
        C2368Lar c2368Lar = (C2368Lar) obj3;
        boolean zA1S = 18m.A1S(r4, c2368Lar);
        C3451LtH c3451LtH = (C3451LtH) l81.A01;
        FbUserSession fbUserSession = (FbUserSession) l81.A00;
        2D0 r30 = new 2D0();
        2D0 r29 = new 2D0();
        20X r6 = 1Rt.A02;
        MigColorScheme migColorScheme = c3451LtH.A07;
        1Rt r16 = Fv7.A0W(Fv5.A0X(r6, migColorScheme));
        ArrayList arrayListA0z = 001.A0z();
        Zxu zxu = c2368Lar.A00;
        acI aci = zxu.A01;
        int iOrdinal = aci.ordinal();
        Float fA0d = 7Bs.A0d();
        if (iOrdinal == 7) {
            1Rt r23 = 2QL.A0Q(2H1.A09(r6, C3451LtH.A03(aci, c3451LtH, c2368Lar.A01.size())), (1S9) null, fA0d, (Float) null, (Float) null);
            2QH r7 = 2QH.A03;
            8ej r19 = 8ei.A00(r4, (1S9) null, 1S9.A06(Fv6.A05(r7)), 1S9.A06(Fv6.A05(r7)), 1S9.A06(Fv6.A05(r7)));
            long jA07 = ANS.A07();
            6C6 r18 = 8et.A0U;
            1PS r9 = r4.A00;
            04s r2 = r9.A03.A01;
            XTE xte = r2.A06;
            boolean z = r2.A0O;
            boolean z2 = r2.A0g;
            Integer num = 0Rv.A00;
            8ek r8 = Fv3.A0b(r9);
            8ek.A05(r8, c2368Lar.A01, C6608NOf.A01(20), new NPP(0, c2368Lar, fbUserSession, c3451LtH, r29));
            c3642LwO = new 8er(r18, r19, (5yA) null, (9S6) null, (2Cj) null, r23, (2rI) null, (5pK) null, 9Pv.A06(r9, xte, AbstractC1601L6u.A03(r9, zA1S ? 1 : 0, jA07), z, z2), r8.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, zA1S, zA1S, zA1S, zA1S, false);
        } else {
            if (iOrdinal != 9) {
                if (iOrdinal != 6) {
                    if (iOrdinal != 4) {
                        new 2QA();
                    } else {
                        MQP mqp = c3451LtH.A04;
                        7HZ r10 = c3451LtH.A00;
                        MY9 my9 = c3451LtH.A06;
                        csz.A0n(fbUserSession);
                        csz.A0g(mqp);
                        C2990Llq c2990Llq = new C2990Llq();
                        c2990Llq.A01 = fbUserSession;
                        c2990Llq.A05 = migColorScheme;
                        c2990Llq.A03 = zxu;
                        c2990Llq.A02 = mqp;
                        c2990Llq.A00 = r10;
                        c2990Llq.A04 = my9;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c2990Llq);
                        1Rt r3 = 2QL.A04(r6);
                        2QH r11 = 2QH.A03;
                        1Rt r24 = 2H1.A09(2H1.A0F(r3, 1S9.A07(r11)), C3451LtH.A03(aci, c3451LtH, c2368Lar.A01.size()));
                        long jA05 = Fv6.A05(r11);
                        2QH r12 = 2QH.A05;
                        8ej r110 = 8ei.A00(r4, (1S9) null, 1S9.A06(Fv6.A05(r12)), 1S9.A06(jA05), 1S9.A06(Fv6.A05(r12)));
                        long jA08 = ANS.A07();
                        6C6 r111 = 8et.A0U;
                        1PS r13 = r4.A00;
                        04s r5 = r13.A03.A01;
                        XTE xte2 = r5.A06;
                        boolean z3 = r5.A0O;
                        boolean z4 = r5.A0g;
                        Integer num2 = 0Rv.A00;
                        8ek r14 = Fv3.A0b(r13);
                        8ek.A05(r14, c2368Lar.A01, C6608NOf.A01(22), new NPP(2, c2368Lar, fbUserSession, c3451LtH, r29));
                        c3642LwO = new 8er(r111, r110, (5yA) null, (9S6) null, (2Cj) null, r24, (2rI) null, (5pK) null, 9Pv.A06(r13, xte2, AbstractC1601L6u.A03(r13, zA1S ? 1 : 0, jA08), z3, z4), r14.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, zA1S, zA1S, zA1S, zA1S, false);
                    }
                } else if (c3451LtH.A05.A07) {
                    MQP mqp2 = c3451LtH.A04;
                    7HZ r15 = c3451LtH.A00;
                    MY9 my10 = c3451LtH.A06;
                    csz.A0n(fbUserSession);
                    csz.A0g(mqp2);
                    C2990Llq c2990Llq2 = new C2990Llq();
                    c2990Llq2.A01 = fbUserSession;
                    c2990Llq2.A05 = migColorScheme;
                    c2990Llq2.A03 = zxu;
                    c2990Llq2.A02 = mqp2;
                    c2990Llq2.A00 = r15;
                    c2990Llq2.A04 = my10;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2990Llq2);
                    List<C2488Lcw> list = c2368Lar.A01;
                    ArrayList arrayListA0z2 = 001.A0z();
                    for (C2488Lcw c2488Lcw : list) {
                        csz.A0q(c2488Lcw, zA1S ? 1 : 0);
                        String str = c2488Lcw.A06;
                        if (str != null) {
                            String strValueOf = String.valueOf(c2488Lcw.A00);
                            String str2 = c2488Lcw.A07;
                            1i4 r112 = 1i4.A6U;
                            String strValueOf2 = String.valueOf(c2488Lcw.A01);
                            int length = str.length();
                            0MK r1 = bJN.A00;
                            r1.DRE();
                            if (length < 35) {
                                f = 0.8f;
                            } else {
                                r1.DRE();
                                f = 0.6f;
                                if (length < 60) {
                                    f = 0.7f;
                                }
                            }
                            String strSubstring = str.substring(0, (int) (f * length));
                            int iA0P = QJX.A0P(strSubstring, ' ', strSubstring.length() - 1);
                            if (iA0P == -1) {
                                iA0P = QJX.A0P(str, ' ', length - 1);
                            }
                            arrayListA0z2.add(new C2485Lct(r112, null, null, strValueOf, str2, "", strValueOf2, 0SF.A0o(str.substring(0, iA0P), "\n", str.substring(iA0P + 1)), new NON(mqp2, c2488Lcw, str, 6), C6608NOf.A01(35), 0));
                        }
                    }
                    91c r17 = new 91c();
                    r17.A00 = arrayListA0z2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c3642LwO = new C3642LwO();
                    c3642LwO.A00 = fbUserSession;
                    c3642LwO.A01 = r17;
                    c3642LwO.A02 = migColorScheme;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                return Fv7.A0d(r16, arrayListA0z);
            }
            MQP mqp3 = c3451LtH.A04;
            7HZ r113 = c3451LtH.A00;
            MY9 my11 = c3451LtH.A06;
            csz.A0n(fbUserSession);
            csz.A0g(mqp3);
            C2990Llq c2990Llq3 = new C2990Llq();
            c2990Llq3.A01 = fbUserSession;
            c2990Llq3.A05 = migColorScheme;
            c2990Llq3.A03 = zxu;
            c2990Llq3.A02 = mqp3;
            c2990Llq3.A00 = r113;
            c2990Llq3.A04 = my11;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2990Llq3);
            1Rt r25 = 2QL.A0Q(2H1.A09(r6, C3451LtH.A03(aci, c3451LtH, c2368Lar.A01.size())), (1S9) null, fA0d, (Float) null, (Float) null);
            2QH r20 = 2QH.A05;
            8ej r114 = 8ei.A00(r4, (1S9) null, 1S9.A07(r20), 1S9.A07(r20), (1S9) null);
            long jA09 = ANS.A07();
            6C6 r115 = 8et.A0U;
            1PS r21 = r4.A00;
            04s r22 = r21.A03.A01;
            XTE xte3 = r22.A06;
            boolean z5 = r22.A0O;
            boolean z6 = r22.A0g;
            Integer num3 = 0Rv.A00;
            8ek r26 = Fv3.A0b(r21);
            8ek.A05(r26, c2368Lar.A01, C6608NOf.A01(21), new NPP(zA1S ? 1 : 0, c2368Lar, fbUserSession, c3451LtH, r30));
            c3642LwO = new 8er(r115, r114, (5yA) null, (9S6) null, (2Cj) null, r25, (2rI) null, (5pK) null, 9Pv.A0A(r21, xte3, AbstractC1601L6u.A03(r21, zA1S ? 1 : 0, jA09), z5, z6), r26.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, zA1S, zA1S, zA1S, zA1S, false);
        }
        arrayListA0z.add(c3642LwO);
        return Fv7.A0d(r16, arrayListA0z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static Object A0E(Object obj, Object obj2, Object obj3) throws 0Up {
        L81 l81 = (L81) obj;
        MIL mil = (MIL) obj3;
        boolean zA1U = 18m.A1U(obj2, mil);
        9A6 r7 = null;
        if (!(mil instanceof C3841Lzf)) {
            if (mil instanceof C3842Lzg) {
                return null;
            }
            throw 18k.A1A();
        }
        2D0 r4 = (2D0) l81.A00;
        int i = r4.element;
        C2485Lct c2485Lct = new C2485Lct(null, null, null, 0SF.A0V("reply_suggestion_", i), ((C3841Lzf) mil).A00, "", null, null, C6608NOf.A01(162), new Fvj(125), i);
        r4.element++;
        C3326LrG c3326LrG = (C3326LrG) l81.A01;
        long j = C3326LrG.A04;
        FbUserSession fbUserSession = c3326LrG.A00;
        MigColorScheme migColorScheme = c3326LrG.A03;
        return new C3571LvE(fbUserSession, 4HX.A0I(), r7, c2485Lct, new C4677MYz(null, 2QF.A0B, 20V.A09, null, null, null, null, 1.0f, 2132410378, 2132410393, 2132410395, migColorScheme.AtU(), zA1U), migColorScheme, C6616NOn.A02(mil, c3326LrG, 112), C6616NOn.A02(mil, c3326LrG, 113), c3326LrG.A03.CzP(), zA1U ? 1 : 0, c3326LrG.A03.CzP(), zA1U ? 1 : 0, 5760);
    }

    public static Object A0F(Object obj, Object obj2, Object obj3) {
        L81 l81 = (L81) obj;
        RecyclerView recyclerView = (RecyclerView) obj3;
        boolean zA1S = 18m.A1S(obj2, recyclerView);
        FbUserSession fbUserSession = (FbUserSession) l81.A00;
        C3644LwQ c3644LwQ = (C3644LwQ) l81.A01;
        MigColorScheme migColorScheme = c3644LwQ.A02;
        C4677MYz c4677MYzA00 = AbstractC4480MRf.A00(20V.A02, zA1S);
        csz.A0n(fbUserSession);
        csz.A0q(migColorScheme, zA1S ? 1 : 0);
        LG0 lg0 = new LG0();
        lg0.A00 = fbUserSession;
        lg0.A02 = migColorScheme;
        lg0.A01 = c4677MYzA00;
        lg0.A03 = 001.A0z();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        recyclerView.A1A(lg0);
        List list = c3644LwQ.A01.A00;
        csz.A0n(list);
        LG0 lg1 = ((LEZ) recyclerView).A01;
        if (lg1 != null) {
            List list2 = lg1.A03;
            csz.A0n(list2);
            LDw lDw = new LDw();
            lDw.A01 = list2;
            lDw.A00 = list;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            2l6 r0 = 2l3.A00(lDw, zA1S);
            list2.clear();
            list2.addAll(list);
            r0.A02(lg1);
        }
        return AbstractC1600L6t.A0a(C1617L7k.A04(recyclerView, 70));
    }

    public static Object A0G(Object obj, Object obj2, Object obj3) {
        L81 l81 = (L81) obj;
        2Gk r9 = (2Gk) obj2;
        long j = ((2Zc) obj3).A00;
        csz.A0q(r9, 0);
        int iMax = 0;
        long jA04 = 2Zd.A04(0, 2Zc.A01(j), 0, Integer.MAX_VALUE);
        int iA03 = 2Zc.A03(j);
        Iterator it = ((List) l81.A01).iterator();
        while (it.hasNext()) {
            1Jx r0 = (1Jx) ((Function1) l81.A00).invoke(it.next());
            csz.A0n(r0);
            5y9 r3 = 9GH.A00(r0, r9, jA04);
            if (r3 != null) {
                iA03 = Math.max(iA03, r3.getWidth());
                iMax = Math.max(iMax, r3.getHeight());
            }
        }
        return Fv8.A0a(Fv4.A0R(Fv3.A0W(1Rt.A02, iA03), iMax), false);
    }

    public static Object A0H(Object obj, Object obj2, Object obj3) {
        L81 l81 = (L81) obj;
        LAZ laz = (LAZ) obj3;
        csz.A0n(obj2);
        csz.A0o(laz);
        C3661Lwh c3661Lwh = (C3661Lwh) l81.A01;
        int i = c3661Lwh.A00;
        int i2 = c3661Lwh.A03;
        float fA02 = Fv5.A02((2Gk) l81.A00, c3661Lwh.A01);
        Paint paint = laz.A03;
        paint.setColor(i);
        Paint paint2 = laz.A04;
        paint2.setColor(i2);
        if (paint.getStrokeWidth() != fA02) {
            paint.setStrokeWidth(fA02);
            paint2.setStrokeWidth(fA02);
            if (!laz.getBounds().isEmpty()) {
                LAZ.A00(18k.A0L(laz), laz);
            }
        }
        C4629MXd c4629MXd = c3661Lwh.A05;
        c4629MXd.A01 = laz;
        laz.A01(c4629MXd.A00);
        return C6569NMr.A01(laz, c3661Lwh, 87);
    }

    public static Object A0I(Object obj, Object obj2, Object obj3) {
        L81 l81 = (L81) obj;
        String str = (String) obj2;
        MQ9 mq9 = (MQ9) obj3;
        csz.A0o(mq9);
        ((fum) l81.A00).invoke(str, mq9);
        LCZ lcz = (LCZ) l81.A01;
        float f = NestedScrollView.A0T;
        NSH nsh = lcz.A07;
        if (nsh != null) {
            AiBotThreadNullStateCreator aiBotThreadNullStateCreator = ((C5774MvK) nsh).A00;
            FbUserSession fbUserSessionA00 = AiBotThreadNullStateCreator.A00(aiBotThreadNullStateCreator);
            if (1y8.A0F(fbUserSessionA00)) {
                K4w k4w = (K4w) 18k.A0n(aiBotThreadNullStateCreator.A0D);
                String strA0j = 18m.A0j(aiBotThreadNullStateCreator.A0L);
                String string = ((5ly) 18k.A0n(aiBotThreadNullStateCreator.A07)).A04.toString();
                String string2 = ((5ly) 18k.A0n(aiBotThreadNullStateCreator.A07)).A01.toString();
                k4w.A04(((5ly) 18k.A0n(aiBotThreadNullStateCreator.A07)).A00, fbUserSessionA00, Long.valueOf(mq9.A01), strA0j, string, string2, mq9.A07, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static Object A0J(Object obj, Object obj2, Object obj3) {
        L81 l81 = (L81) obj;
        TextView textView = (TextView) obj3;
        boolean zA1S = 18m.A1S(obj2, textView);
        textView.setBackground((Drawable) l81.A00);
        C3657Lwd c3657Lwd = (C3657Lwd) l81.A01;
        AbstractC1601L6u.A1L(textView, c3657Lwd.A03);
        textView.setHintTextColor(c3657Lwd.A03.Ccl());
        textView.setTextSize(zA1S ? 1 : 0, 16.0f);
        textView.setHint(c3657Lwd.A00);
        textView.setSingleLine();
        textView.setImeOptions(33554438);
        return AbstractC1600L6t.A0a(C1629L7w.A03(textView, 168));
    }

    public static L81 A0K(Object obj, Object obj2, int i) {
        return new L81(obj, obj2, i);
    }

    @NeverInline
    public static void A0L(1RE r1, Object obj, Object obj2, Object[] objArr, int i) {
        r1.A02(new L81(obj, obj2, i), objArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0Up {
        int i;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int i2;
        Drawable drawableA08;
        Drawable.ConstantState constantState;
        float fFloatValue;
        fum fumVar;
        int i3 = this.$t;
        switch (i3) {
            case 0:
                boolean zA1U = 18m.A1U(obj, obj2);
                Number number = (Number) this.A00;
                AtomicInteger atomicInteger = LHU.A09;
                return number != null ? new 2IP(Fv5.A0P(1Rt.A02, number.floatValue()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(obj2), zA1U) : obj2;
            case TonePalette.NEUTRAL /* 1 */:
                return A0D(this, obj, obj2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                M4U m4u = (M4U) obj2;
                csz.A0n(obj);
                csz.A0o(m4u);
                C4602MWb c4602MWb = (C4602MWb) this.A00;
                C3674Lwu c3674Lwu = (C3674Lwu) this.A01;
                long j = C3674Lwu.A01;
                AbstractC4520MSx abstractC4520MSx = c3674Lwu.A00;
                csz.A0o(abstractC4520MSx);
                c4602MWb.A00 = m4u;
                m4u.A06(abstractC4520MSx);
                return AbstractC1600L6t.A0a(C6566NMo.A07(123));
            case 3:
                return A0H(this, obj, obj2);
            case 4:
                MMT mmt = (MMT) obj2;
                csz.A0n(obj);
                csz.A0o(mmt);
                C3152LoS c3152LoS = (C3152LoS) this.A01;
                return MRW.A00(c3152LoS.A01, c3152LoS.A03, mmt.A01, (Function1) this.A00, c3152LoS.A0A, c3152LoS.A0B);
            case 5:
                return A0I(this, obj, obj2);
            case 6:
                LBR lbr = (LBR) obj2;
                csz.A0n(obj);
                csz.A0o(lbr);
                lbr.A01 = ((C3652LwY) this.A01).A00;
                int[] iArr = (int[]) this.A00;
                csz.A0q(iArr, 0);
                lbr.A04 = iArr;
                if (iArr.length >= 3) {
                    lbr.A02.setColor(iArr[0]);
                }
                return AbstractC1600L6t.A0a(C1629L7w.A03(lbr, 152));
            case 7:
                return A0G(this, obj, obj2);
            case 8:
                return A0J(this, obj, obj2);
            case 9:
                int iA00 = 001.A00(obj);
                int iA01 = 001.A00(obj2);
                L88.A00((2Vu) this.A00, iA00, 9);
                ((QqK) this.A01).A09.A09(iA01);
                return Unit.INSTANCE;
            case 10:
                return ((fum) this.A00).invoke(this.A01, Integer.valueOf(2Zc.A01(((2Zc) obj2).A00)));
            case 11:
                R3u r3u = (R3u) obj2;
                csz.A0n(obj);
                csz.A0o(r3u);
                if (this.A01 != null) {
                    AbstractC4475MRa.A00(r3u);
                } else {
                    ((fum) this.A00).invoke(obj, r3u);
                }
                return Unit.INSTANCE;
            case 12:
                Boolean bool = true;
                if (bool.equals(obj2)) {
                    ((BOq) this.A01).A03 = true;
                    Function0 function0 = (Function0) ((1G5) this.A00).element;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                return Unit.INSTANCE;
            case 13:
                return A0F(this, obj, obj2);
            case 14:
                LithoView lithoView = (LithoView) obj2;
                csz.A0n(obj);
                csz.A0o(lithoView);
                ComponentTree componentTree = (ComponentTree) this.A00;
                componentTree.A0U(((8sg) this.A01).A00);
                lithoView.A13(componentTree);
                return new 2bA(new C1617L7k(lithoView, 77));
            case 15:
                return A0E(this, obj, obj2);
            case 16:
                C2451LcI c2451LcI = (C2451LcI) obj;
                StatusElementModel statusElementModel = (StatusElementModel) obj2;
                csz.A0n(c2451LcI);
                csz.A0o(statusElementModel);
                for (Object obj3 : (List) this.A00) {
                    if (csz.areEqual(((C2451LcI) obj3).A02, c2451LcI.A02)) {
                        if (obj3 == null || (fumVar = ((C3192Lp6) this.A01).A0J) == null) {
                            Function1 function1 = ((C3192Lp6) this.A01).A0D;
                            M1N m1n = new M1N();
                            m1n.A00 = statusElementModel;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            function1.invoke(m1n);
                        } else {
                            fumVar.invoke(obj3, statusElementModel);
                        }
                        return Unit.INSTANCE;
                    }
                }
                Function1 function2 = ((C3192Lp6) this.A01).A0D;
                M1N m1n2 = new M1N();
                m1n2.A00 = statusElementModel;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(m1n2);
                return Unit.INSTANCE;
            case 17:
                TextView textView = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView);
                Float f = ((L9M) this.A01).A0C;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    L9R l9r = ((L9P) this.A00).A03;
                    if (l9r == null) {
                        throw 001.A0P();
                    }
                    fFloatValue = l9r.A00;
                }
                textView.setLetterSpacing(fFloatValue);
                i = 110;
                return new 2bA(new L7B(i));
            case 18:
                TextView textView2 = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView2);
                L9R l9r2 = ((L9P) this.A00).A03;
                if (l9r2 == null) {
                    throw 001.A0P();
                }
                L9M l9m = (L9M) this.A01;
                Float f2 = l9m.A0B;
                Float f3 = l9m.A0A;
                float f4 = l9r2.A01;
                float fFloatValue2 = l9r2.A02;
                if (f2 != null) {
                    float fFloatValue3 = f2.floatValue();
                    float fontMetrics = textView2.getPaint().getFontMetrics(null);
                    f4 = fFloatValue3 == fontMetrics ? 0.0f : fFloatValue3 - fontMetrics;
                }
                if (f3 != null) {
                    fFloatValue2 = f3.floatValue();
                }
                textView2.setLineSpacing(f4, fFloatValue2);
                i = 111;
                return new 2bA(new L7B(i));
            case 19:
                TextView textView3 = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView3);
                if (L9H.A01()) {
                    L9R l9r3 = ((L9P) this.A00).A03;
                    if (l9r3 == null) {
                        throw 001.A0P();
                    }
                    Drawable drawableNewDrawable = l9r3.A0E;
                    Integer num = ((L9M) this.A01).A0E;
                    if (num != null && drawableNewDrawable != null && (constantState = drawableNewDrawable.getConstantState()) != null) {
                        drawableNewDrawable = constantState.newDrawable();
                        csz.A0a(drawableNewDrawable);
                        drawableNewDrawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.SRC_OVER));
                    }
                    L9U.A00(drawableNewDrawable, textView3);
                }
                i = 112;
                return new 2bA(new L7B(i));
            case 20:
                View view = (View) obj2;
                csz.A0n(obj);
                csz.A0o(view);
                Integer num2 = ((L9M) this.A01).A0D;
                if (num2 != null) {
                    drawableA08 = Fv3.A08(num2.intValue());
                } else {
                    L9R l9r4 = ((L9P) this.A00).A03;
                    if (l9r4 == null) {
                        throw 001.A0P();
                    }
                    drawableA08 = l9r4.A0D;
                }
                view.setBackgroundDrawable(drawableA08);
                i = 113;
                return new 2bA(new L7B(i));
            case 21:
                TextView textView4 = (TextView) obj2;
                csz.A0n(obj);
                csz.A0q(textView4, 1);
                T1F t1f = ((L9M) this.A01).A04;
                if (t1f != null) {
                    int iOrdinal = t1f.ordinal();
                    i2 = 6;
                    if (iOrdinal != 0) {
                        i2 = 2;
                        if (iOrdinal != 1) {
                            i2 = 5;
                            if (iOrdinal != 2) {
                                if (iOrdinal == 3) {
                                    i2 = 3;
                                } else {
                                    if (iOrdinal != 4) {
                                        throw 18k.A1A();
                                    }
                                    i2 = 4;
                                }
                            }
                        }
                    }
                } else {
                    L9R l9r5 = ((L9P) this.A00).A03;
                    if (l9r5 == null) {
                        throw 001.A0P();
                    }
                    i2 = l9r5.A06;
                }
                textView4.setImeOptions(i2);
                i = 114;
                return new 2bA(new L7B(i));
            case 22:
                TextInputView textInputView = (TextInputView) obj2;
                csz.A0n(obj);
                csz.A0o(textInputView);
                L9P l9p = (L9P) this.A00;
                l9p.A03 = L9R.A00(textInputView);
                l9p.A02 = textInputView;
                CharSequence charSequence = l9p.A05;
                if (charSequence == null) {
                    charSequence = ((L9M) this.A01).A09;
                }
                textInputView.setText(charSequence);
                L9Q l9q = new L9Q();
                csz.A0n(l9p);
                ViewOnFocusChangeListenerC5444Mpz viewOnFocusChangeListenerC5444Mpz = new ViewOnFocusChangeListenerC5444Mpz(l9p, 1);
                l9q.A00.add(viewOnFocusChangeListenerC5444Mpz);
                textInputView.setOnFocusChangeListener(l9q);
                textInputView.addTextChangedListener(l9p.A01);
                return new 2bA(new L7M(26, l9p, textInputView, l9q, viewOnFocusChangeListenerC5444Mpz));
            case 23:
                TextView textView5 = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView5);
                Integer num3 = ((L9M) this.A01).A0I;
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    L9R l9r6 = ((L9P) this.A00).A03;
                    if (l9r6 == null) {
                        throw 001.A0P();
                    }
                    iIntValue3 = l9r6.A08;
                }
                textView5.setMaxLines(iIntValue3);
                i = 117;
                return new 2bA(new L7B(i));
            case 24:
                int iA02 = 001.A00(obj);
                int iA03 = 001.A00(obj2);
                EditText editText = (EditText) this.A01;
                int maxLines = editText.getMaxLines();
                if (maxLines == -1 || iA03 <= maxLines || iA02 < maxLines) {
                    ANR.A1M(this.A00, editText.getText().subSequence(0, editText.getText().length()));
                }
                return Unit.INSTANCE;
            case 25:
                EditText editText2 = (EditText) obj2;
                csz.A0n(obj);
                csz.A0o(editText2);
                1G5 r3 = new 1G5();
                String str = ((L9M) this.A01).A0N;
                if (str != null && str.length() != 0) {
                    C5420Mpb c5420Mpb = new C5420Mpb(editText2, str);
                    r3.element = c5420Mpb;
                    ((L9P) this.A00).A01.A02.add(c5420Mpb);
                }
                return new 2bA(new C1664L9f(this.A00, r3, 75));
            case 26:
                csz.A0n(obj);
                Function0 function3 = ((L9M) this.A01).A0Q;
                if (function3 != null) {
                    ((L9P) this.A00).A01.A00 = new C5413MpU(function3, 5);
                }
                return new 2bA(new L7G(this.A00, 5));
            case 27:
                View view2 = (View) obj2;
                csz.A0n(obj);
                csz.A0o(view2);
                String str2 = ((L9M) this.A01).A0M;
                if (str2 != null) {
                    Context context = (Context) this.A00;
                    csz.A0n(context);
                    L9W.A00.A04(context, view2, str2);
                }
                i = 118;
                return new 2bA(new L7B(i));
            case 28:
                TextView textView6 = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView6);
                CharSequence charSequence2 = ((L9M) this.A01).A08;
                if (charSequence2 == null) {
                    L9R l9r7 = ((L9P) this.A00).A03;
                    if (l9r7 == null) {
                        throw 001.A0P();
                    }
                    charSequence2 = l9r7.A0J;
                }
                textView6.setHint(charSequence2);
                i = 116;
                return new 2bA(new L7B(i));
            case 29:
                TextView textView7 = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView7);
                Integer num4 = ((L9M) this.A01).A0H;
                if (num4 != null) {
                    textView7.setHintTextColor(num4.intValue());
                } else {
                    L9R l9r8 = ((L9P) this.A00).A03;
                    if (l9r8 == null) {
                        throw 001.A0P();
                    }
                    textView7.setHintTextColor(l9r8.A09);
                }
                i = 120;
                return new 2bA(new L7B(i));
            case 30:
                TextView textView8 = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView8);
                Integer num5 = ((L9M) this.A01).A0G;
                if (num5 != null) {
                    iIntValue2 = num5.intValue();
                } else {
                    L9R l9r9 = ((L9P) this.A00).A03;
                    if (l9r9 == null) {
                        throw 001.A0P();
                    }
                    iIntValue2 = l9r9.A05;
                }
                textView8.setHighlightColor(iIntValue2);
                i = 121;
                return new 2bA(new L7B(i));
            case 31:
                TextView textView9 = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView9);
                Integer num6 = ((L9M) this.A01).A0F;
                if (num6 != null) {
                    iIntValue = num6.intValue();
                } else {
                    L9R l9r10 = ((L9P) this.A00).A03;
                    if (l9r10 == null) {
                        throw 001.A0P();
                    }
                    iIntValue = l9r10.A04;
                }
                textView9.setGravity(iIntValue);
                i = 122;
                return new 2bA(new L7B(i));
            case 32:
                View view3 = (View) obj2;
                csz.A0n(obj);
                csz.A0o(view3);
                Rect rect = ((L9M) this.A01).A00;
                if (rect == null) {
                    L9R l9r11 = ((L9P) this.A00).A03;
                    if (l9r11 == null) {
                        throw 001.A0P();
                    }
                    rect = l9r11.A0B;
                }
                view3.setPadding(rect.left, rect.top, rect.right, rect.bottom);
                i = 123;
                return new 2bA(new L7B(i));
            case 33:
                EditText editText3 = (EditText) obj2;
                csz.A0q(obj, 0);
                csz.A0o(editText3);
                L9M l9m2 = (L9M) this.A01;
                L9L l9l = l9m2.A07;
                if (l9l != null) {
                    editText3.setTextSize(l9l.A01, l9l.A00);
                    if (l9m2.A0U) {
                        1qi r2 = new 1qi(1qe.A0D(NCU.A00, QJb.A0h(((L9P) this.A00).A01.A02)));
                        while (r2.hasNext()) {
                            ((C5422Mpd) r2.next()).afterTextChanged(editText3.getText());
                        }
                    }
                } else {
                    L9R l9r12 = ((L9P) this.A00).A03;
                    if (l9r12 == null) {
                        throw 001.A0P();
                    }
                    editText3.setTextSize(0, l9r12.A03);
                }
                i = 125;
                return new 2bA(new L7B(i));
            case 34:
                TextView textView10 = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView10);
                Integer num7 = ((L9M) this.A01).A0J;
                if (num7 != null) {
                    textView10.setTextColor(num7.intValue());
                } else {
                    L9R l9r13 = ((L9P) this.A00).A03;
                    if (l9r13 == null) {
                        throw 001.A0P();
                    }
                    ColorStateList colorStateList = l9r13.A0A;
                    if (colorStateList != null) {
                        textView10.setTextColor(colorStateList);
                    }
                }
                i = 126;
                return new 2bA(new L7B(i));
            default:
                return A00(i3, this, obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L81(Object obj, Object obj2, int i) {
        super(2);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
