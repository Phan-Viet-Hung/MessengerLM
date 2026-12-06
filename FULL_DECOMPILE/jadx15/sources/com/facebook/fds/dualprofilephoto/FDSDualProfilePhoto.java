package com.facebook.fds.dualprofilephoto;

import X.001;
import X.02y;
import X.0S4;
import X.0Up;
import X.18k;
import X.18m;
import X.18n;
import X.1Jx;
import X.1Rt;
import X.1S9;
import X.1js;
import X.20X;
import X.2Gk;
import X.2H1;
import X.2JS;
import X.2JV;
import X.2QL;
import X.2ZX;
import X.4HW;
import X.4HX;
import X.4MF;
import X.5vf;
import X.65P;
import X.7Bs;
import X.ANS;
import X.AbstractC1600L6t;
import X.AbstractC1603L6w;
import X.AbstractC1610L7d;
import X.AbstractC2350LaZ;
import X.AbstractC2351Laa;
import X.AbstractC3495Ltz;
import X.AbstractC4468MQt;
import X.AbstractC5343Mmn;
import X.C1836LHj;
import X.C2343LaS;
import X.C2455LcM;
import X.C5073MgV;
import X.C5087Mgl;
import X.Dhg;
import X.EnumC4057MAc;
import X.Fv3;
import X.Fv5;
import X.Fv7;
import X.LA9;
import X.LHi;
import X.MAW;
import X.MAX;
import X.MED;
import X.MM5;
import X.MR9;
import X.NQM;
import X.NSA;
import X.NSB;
import X.csz;
import android.R;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSDualProfilePhoto extends AbstractC3495Ltz {
    public static final int MIN_TOUCH_TARGET_SIZE_DP = 44;
    public static final int PRESS_ANIMATION_DURATION_MS = 0;
    public static final int RELEASE_ANIMATION_DURATION_MS = 100;
    public final AbstractC2350LaZ backgroundPhoto;
    public final NQM badgeAddOn;
    public final MED dualProfilePhotoSize;
    public final boolean enableAntialiasing;
    public final C1836LHj fdsStyle;
    public final AbstractC2351Laa foregroundPhoto;
    public final C5087Mgl onClick;
    public final 1js parentBackgroundColor;
    public final MAW parentContentType;
    public final MAX type;
    public static final CallerContext CALLER_CONTEXT = CallerContext.A0A("FDSDualProfilePhoto");
    public static final int[] PRESSED_ENABLED_STATE_SET = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FDSDualProfilePhoto(AbstractC2351Laa abstractC2351Laa, AbstractC2350LaZ abstractC2350LaZ, MED med, MAX max, NQM nqm, C5087Mgl c5087Mgl, 1js r8, MAW maw, boolean z, C1836LHj c1836LHj) {
        super("FDSDualProfilePhoto");
        18n.A1B(abstractC2351Laa, abstractC2350LaZ, med, max);
        csz.A0j(r8);
        csz.A0k(maw);
        this.foregroundPhoto = abstractC2351Laa;
        this.backgroundPhoto = abstractC2350LaZ;
        this.dualProfilePhotoSize = med;
        this.type = max;
        this.badgeAddOn = nqm;
        this.onClick = c5087Mgl;
        this.parentBackgroundColor = r8;
        this.parentContentType = maw;
        this.enableAntialiasing = z;
        this.fdsStyle = c1836LHj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:10:0x009c  */
    /* JADX WARN: Code duplicated, block: B:13:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:19:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:21:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:24:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:27:0x0169  */
    /* JADX WARN: Code duplicated, block: B:9:0x009a A[DONT_INVERT] */
    /* JADX INFO: renamed from: ProfilePhoto-5Lecgwg, reason: not valid java name */
    private final 1Jx m290ProfilePhoto5Lecgwg(65P r37, String str, String str2, NSA nsa, EnumC4057MAc enumC4057MAc, boolean z, long j, Drawable drawable) throws 0Up {
        NSB nsb;
        Function1 function1;
        C1836LHj c1836LHj;
        long jA07;
        1S9 r31;
        1S9 r1;
        1S9 r29;
        1Rt r3;
        1S9 r33;
        AbstractC1610L7d abstractC1610L7dA0D;
        20X r10;
        int iOrdinal;
        2JS r6;
        int iOrdinal2;
        int iFzs = r37.Fzs(this.dualProfilePhotoSize.mappedSize.FuS());
        int iFzs2 = r37.Fzs(j);
        int iFzs3 = r37.Fzs(this.dualProfilePhotoSize.containerSize);
        boolean zA1W = 001.A1W(this.type, MAX.CHAT);
        C2343LaS c2343LaS = new C2343LaS();
        c2343LaS.A02 = iFzs;
        c2343LaS.A00 = iFzs2;
        c2343LaS.A01 = iFzs3;
        c2343LaS.A04 = zA1W;
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        paintA0F.setAntiAlias(true);
        paintA0F.setDither(true);
        paintA0F.setFilterBitmap(true);
        7Bs.A1B(paintA0F, PorterDuff.Mode.CLEAR);
        c2343LaS.A03 = paintA0F;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        LHi lHi = C1836LHj.A00;
        2ZX r7 = 2ZX.A02;
        AbstractC1610L7d abstractC1610L7dA0M = lHi.A0M(r7);
        MAX max = this.type;
        AbstractC4468MQt abstractC4468MQt = AbstractC4468MQt.$redex_init_class;
        int iOrdinal3 = max.ordinal();
        if (iOrdinal3 == 0) {
            if (!z) {
                AbstractC1610L7d abstractC1610L7dA0L = abstractC1610L7dA0M.A0L(2JS.A07);
                long jA08 = ANS.A07();
                nsb = null;
                function1 = null;
                c1836LHj = (C1836LHj) AbstractC1610L7d.A0D(abstractC1610L7dA0L, null, 1S9.A06(jA08), 1S9.A06(jA08), null, null);
                CallerContext callerContext = CALLER_CONTEXT;
                1js r4 = this.parentBackgroundColor;
                boolean z2 = this.enableAntialiasing;
                C2455LcM c2455LcM = new C2455LcM();
                c2455LcM.A00 = c2343LaS;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new FDSProfilePhoto(drawable, callerContext, r4, c1836LHj, c2455LcM, nsa, enumC4057MAc, nsb, function1, str, str2, function1, z2);
            }
            AbstractC1610L7d abstractC1610L7dA0L2 = abstractC1610L7dA0M.A0L(2JS.A06);
            jA07 = ANS.A07();
            r31 = null;
            r1 = null;
            r29 = null;
            r3 = null;
            r33 = null;
            abstractC1610L7dA0D = AbstractC1610L7d.A0D(abstractC1610L7dA0L2, null, null, null, 1S9.A06(jA07), 1S9.A06(jA07));
            r10 = 1Rt.A02;
            1Rt r11 = 2QL.A0U(r10, r7);
            iOrdinal = this.type.ordinal();
            if (iOrdinal != 0) {
                r6 = 2JS.A06;
            } else {
                if (iOrdinal == 1) {
                    throw 18k.A1A();
                }
                r6 = 2JS.A07;
            }
            1Rt r26 = 2QL.A0R(r11, r6);
            iOrdinal2 = this.type.ordinal();
            if (iOrdinal2 != 0) {
                r31 = 1S9.A06(jA07);
            } else if (iOrdinal2 != 1) {
                throw 18k.A1A();
            }
            if (iOrdinal2 != 0) {
                r29 = 1S9.A06(jA07);
            }
            1Rt r8 = 2QL.A0P(r26, r1, r1, r29, r1, r31, 1S9.A06(jA07), r33, r1);
            if (this.parentContentType != MAW.ON_MEDIA) {
                r3 = 2QL.A00(MR9.A00(r37, new C5073MgV(1S9.A06(j), Integer.valueOf(Fv5.A01(this.parentBackgroundColor, r37.BMg()))), Fv7.A0x((this.dualProfilePhotoSize.photoSizePx + (r37.Fzs(j) * 2)) / 2)), r10);
            }
            return new 2JV(2QL.A0Q(r8, r1, 7Bs.A0d(), r1, r1).A00(r3), r1, r1, r1, r1, r1, r1, r1, r1, Fv3.A10(new FDSProfilePhoto(drawable, CALLER_CONTEXT, this.parentBackgroundColor, (C1836LHj) abstractC1610L7dA0D.A0M(2ZX.A03), r1, nsa, enumC4057MAc, r1, r1, str, str2, r1, this.enableAntialiasing), Fv3.A0a()), false);
        }
        if (iOrdinal3 != 1) {
            throw 18k.A1A();
        }
        if (!z) {
            AbstractC1610L7d abstractC1610L7dA0L3 = abstractC1610L7dA0M.A0L(2JS.A06);
            long jA09 = ANS.A07();
            function1 = null;
            nsb = null;
            c1836LHj = (C1836LHj) AbstractC1610L7d.A0D(abstractC1610L7dA0L3, null, null, 1S9.A06(jA09), 1S9.A06(jA09), null);
            CallerContext callerContext2 = CALLER_CONTEXT;
            1js r5 = this.parentBackgroundColor;
            boolean z3 = this.enableAntialiasing;
            C2455LcM c2455LcM2 = new C2455LcM();
            c2455LcM2.A00 = c2343LaS;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new FDSProfilePhoto(drawable, callerContext2, r5, c1836LHj, c2455LcM2, nsa, enumC4057MAc, nsb, function1, str, str2, function1, z3);
        }
        AbstractC1610L7d abstractC1610L7dA0L4 = abstractC1610L7dA0M.A0L(2JS.A07);
        jA07 = ANS.A07();
        r31 = null;
        r1 = null;
        r29 = null;
        r3 = null;
        r33 = null;
        abstractC1610L7dA0D = AbstractC1610L7d.A0D(abstractC1610L7dA0L4, null, 1S9.A06(jA07), null, null, 1S9.A06(jA07));
        r10 = 1Rt.A02;
        1Rt r12 = 2QL.A0U(r10, r7);
        iOrdinal = this.type.ordinal();
        if (iOrdinal != 0) {
            r6 = 2JS.A06;
        } else {
            if (iOrdinal == 1) {
                throw 18k.A1A();
            }
            r6 = 2JS.A07;
        }
        1Rt r27 = 2QL.A0R(r12, r6);
        iOrdinal2 = this.type.ordinal();
        if (iOrdinal2 != 0) {
            r31 = 1S9.A06(jA07);
        } else if (iOrdinal2 != 1) {
            throw 18k.A1A();
        }
        if (iOrdinal2 != 0) {
            r29 = 1S9.A06(jA07);
        }
        1Rt r9 = 2QL.A0P(r27, r1, r1, r29, r1, r31, 1S9.A06(jA07), r33, r1);
        if (this.parentContentType != MAW.ON_MEDIA) {
            r3 = 2QL.A00(MR9.A00(r37, new C5073MgV(1S9.A06(j), Integer.valueOf(Fv5.A01(this.parentBackgroundColor, r37.BMg()))), Fv7.A0x((this.dualProfilePhotoSize.photoSizePx + (r37.Fzs(j) * 2)) / 2)), r10);
        }
        return new 2JV(2QL.A0Q(r9, r1, 7Bs.A0d(), r1, r1).A00(r3), r1, r1, r1, r1, r1, r1, r1, r1, Fv3.A10(new FDSProfilePhoto(drawable, CALLER_CONTEXT, this.parentBackgroundColor, (C1836LHj) abstractC1610L7dA0D.A0M(2ZX.A03), r1, nsa, enumC4057MAc, r1, r1, str, str2, r1, this.enableAntialiasing), Fv3.A0a()), false);
    }

    /* JADX INFO: renamed from: ProfilePhoto-5Lecgwg$default, reason: not valid java name */
    public static /* synthetic */ 1Jx m291ProfilePhoto5Lecgwg$default(FDSDualProfilePhoto fDSDualProfilePhoto, 65P r2, String str, String str2, NSA nsa, EnumC4057MAc enumC4057MAc, boolean z, long j, Drawable drawable, int i, Object obj) {
        if ((i & 64) != 0) {
            drawable = null;
        }
        return fDSDualProfilePhoto.m290ProfilePhoto5Lecgwg(r2, str, str2, nsa, enumC4057MAc, z, j, drawable);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final 02y availabilityBadgeMargin(MED med, MAX max) throws 0Up {
        int i;
        int iValueOf;
        int iValueOf2;
        AbstractC4468MQt abstractC4468MQt = AbstractC4468MQt.$redex_init_class;
        int iOrdinal = max.ordinal();
        Integer numA0l = 4HW.A0l();
        if (iOrdinal == 0) {
            switch (med.ordinal()) {
                case 0:
                case TonePalette.NEUTRAL /* 1 */:
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    return new 02y(1, 1);
                case 3:
                case 8:
                    return 02y.A00(numA0l, 1);
                case 4:
                case 5:
                    return 4HX.A0v(1, 0);
                case 6:
                    break;
                case 7:
                    return 02y.A00(2, 1);
                default:
                    throw 18k.A1A();
            }
        } else {
            if (iOrdinal != 1) {
                throw 18k.A1A();
            }
            int i2 = 7;
            int i3 = 5;
            switch (med.ordinal()) {
                case 0:
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    i = 5;
                    return 02y.A00(i, numA0l);
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    i = 7;
                    return 02y.A00(i, numA0l);
                case 3:
                    i3 = 8;
                case 4:
                    iValueOf = Integer.valueOf(i3);
                    iValueOf2 = 4;
                    return 02y.A00(iValueOf, iValueOf2);
                case 5:
                    iValueOf = 5;
                    i2 = 6;
                    iValueOf2 = Integer.valueOf(i2);
                    return 02y.A00(iValueOf, iValueOf2);
                case 6:
                    iValueOf = 13;
                    iValueOf2 = Integer.valueOf(i2);
                    return 02y.A00(iValueOf, iValueOf2);
                case 7:
                    iValueOf = 11;
                    iValueOf2 = 13;
                    return 02y.A00(iValueOf, iValueOf2);
                case 8:
                    iValueOf = 18;
                    i2 = 16;
                    iValueOf2 = Integer.valueOf(i2);
                    return 02y.A00(iValueOf, iValueOf2);
                default:
                    throw 18k.A1A();
            }
        }
        return 02y.A00(numA0l, 2);
    }

    private final C1836LHj badgeStyle(int i, int i2) {
        return (C1836LHj) AbstractC1610L7d.A0D(C1836LHj.A00.A0M(2ZX.A02), null, null, null, Fv7.A0w(i2), 1S9.A06(Fv3.A03(i)));
    }

    private final String contentDescription() {
        throw 001.A0U("getContentDescription");
    }

    private final Drawable createDualPhotoOverlayDrawable(65P r2, 4MF r3) {
        return new LA9(r3, this, r2);
    }

    private final Drawable maybeAddForegroundPressedStateDrawable(65P r4, 4MF r5) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(PRESSED_ENABLED_STATE_SET, new LA9(r5, this, r4));
        stateListDrawable.setEnterFadeDuration(0);
        stateListDrawable.setExitFadeDuration(100);
        return stateListDrawable;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065 A[PHI: r2
      0x0065: PHI (r2v2 int) = (r2v1 int), (r2v3 int) binds: [B:16:0x0049, B:6:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    private final 02y recentlyActiveBadgeMargin(MED med, MAX max) throws 0Up {
        int i;
        AbstractC4468MQt abstractC4468MQt = AbstractC4468MQt.$redex_init_class;
        int iOrdinal = max.ordinal();
        int iValueOf = -2;
        Integer numA0w = AbstractC1600L6t.A0w();
        int iValueOf2 = 2;
        if (iOrdinal == 0) {
            int i2 = -4;
            i = -1;
            switch (med.ordinal()) {
                case 0:
                    i2 = -5;
                    iValueOf2 = Integer.valueOf(i2);
                    return 02y.A00(iValueOf2, 1);
                case TonePalette.NEUTRAL /* 1 */:
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    iValueOf2 = Integer.valueOf(i2);
                    return 02y.A00(iValueOf2, 1);
                case 3:
                    break;
                case 4:
                case 5:
                    iValueOf = Integer.valueOf(i);
                    break;
                case 6:
                    return 02y.A00(1, 2);
                case 7:
                    return 02y.A00(iValueOf2, 1);
                case 8:
                    return 02y.A00(numA0w, 0);
                default:
                    throw 18k.A1A();
            }
        } else {
            if (iOrdinal != 1) {
                throw 18k.A1A();
            }
            int i3 = 11;
            i = 3;
            switch (med.ordinal()) {
                case 0:
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    return new 02y(0, 0);
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                case 4:
                case 5:
                    iValueOf = Integer.valueOf(i);
                    break;
                case 3:
                    return 02y.A00(numA0w, 0);
                case 6:
                    i3 = 10;
                    iValueOf = Integer.valueOf(i3);
                    break;
                case 7:
                    iValueOf = Integer.valueOf(i3);
                    break;
                case 8:
                    return AbstractC1603L6w.A0s(21, 11);
                default:
                    throw 18k.A1A();
            }
        }
        return 02y.A00(iValueOf, 0);
    }

    private final 1Jx renderBadge() {
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r5, MM5 mm5) throws 0S4 {
        boolean zA1U = 18m.A1U(r5, mm5);
        long j = this.dualProfilePhotoSize.containerSize;
        r5.A09(731931035, zA1U ? 1 : 0);
        try {
            AbstractC5343Mmn.A07(mm5, 5vf.A0Y, r5);
            r5.A07();
            r5.A09(731931036, zA1U ? 1 : 0);
            AbstractC5343Mmn.A07(mm5, 5vf.A0Z, r5);
            r5.A07();
            AbstractC4468MQt abstractC4468MQt = AbstractC4468MQt.$redex_init_class;
            2H1.A09(2H1.A0E(1Rt.A02, j), j);
            contentDescription();
            throw 0S4.createAndThrow();
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }

    public /* synthetic */ FDSDualProfilePhoto(AbstractC2351Laa abstractC2351Laa, AbstractC2350LaZ abstractC2350LaZ, MED med, MAX max, NQM nqm, C5087Mgl c5087Mgl, 1js r9, MAW maw, boolean z, C1836LHj c1836LHj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2351Laa, abstractC2350LaZ, (i & 4) != 0 ? MED.A02 : med, (i & 8) != 0 ? MAX.DUAL_PROFILE : max, (i & 16) != 0 ? null : nqm, (i & 32) != 0 ? null : c5087Mgl, (i & 64) != 0 ? 1js.A2N : r9, (i & 128) != 0 ? MAW.DEFAULT : maw, Dhg.A1P(i & 256, z), (i & 512) != 0 ? null : c1836LHj);
    }
}
