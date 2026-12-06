package X;

import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextWatcher;
import androidx.lifecycle.LifecycleCoroutineScope;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.presence.note.presentation.models.NoteUserProfileStyle;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3619Lw0 extends 1NX {
    public static final 1PX A0Q = Fv6.A0H(1.0f);
    public float A00;
    public int A01;
    public InputFilter A02;
    public TextWatcher A03;
    public LifecycleCoroutineScope A04;
    public 2lG A05;
    public 8eU A06;
    public FbUserSession A07;
    public 1Jx A08;
    public 1Pz A09;
    public MigColorScheme A0A;
    public GIFMetadata A0B;
    public 4aA A0C;
    public C2524Lds A0D;
    public LyricsEntry A0E;
    public MusicData A0F;
    public InterfaceC6744NTn A0G;
    public GwK A0H;
    public String A0I;
    public String A0J;
    public List A0K;
    public AtomicReference A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    public static final 1Jx A03(1Jx r2, boolean z, boolean z2) {
        if (z2) {
            return Fv7.A0d(2QR.A00(1Rt.A02, z ? 0 : 4), 18l.A0w(r2));
        }
        if (z) {
            return r2;
        }
        return null;
    }

    private final boolean A04(65P r4) {
        18w r1 = 18w.A00(98853);
        if (2Q3.A05(Fv3.A05(r4))) {
            return false;
        }
        r1.get();
        return 18k.A09(18l.A0M(this.A07), 72621351448543902L) == 1;
    }

    private final boolean A05(2Vu r6, List list) {
        if (this.A0D.A0A) {
            return ANR.A1Y(list);
        }
        if (this.A0B == null) {
            boolean z = C5412MpT.A00(Fv3.A0x(r6)) <= this.A01;
            if (this.A0F != null) {
                return z;
            }
            if (!z || Fv8.A10(r6).length() <= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0409  */
    /* JADX WARN: Code duplicated, block: B:151:0x0448  */
    /* JADX WARN: Code duplicated, block: B:176:0x055b  */
    /* JADX WARN: Code duplicated, block: B:183:0x059b  */
    /* JADX WARN: Code duplicated, block: B:260:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:77:0x024a  */
    /* JADX WARN: Code duplicated, block: B:85:0x028c  */
    public 1Jx render(2Gk r89) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iA00;
        5LN r55;
        boolean z5;
        NotePresentation notePresentation;
        boolean z6;
        Gaf gbB;
        String str;
        NoteTypeEnum noteTypeEnum;
        String str2;
        boolean z7;
        csz.A0q(r89, 0);
        r89.A09(-173717093, 0);
        try {
            C6559NMh c6559NMhA02 = C6559NMh.A02(this, 21);
            Object[] objArr = 1OA.A00;
            2Vu r40 = Fv5.A0I(r89, c6559NMhA02, objArr);
            r89.A09(-173717092, 0);
            2Vu r26 = L7B.A03(r89, objArr, 2);
            r89.A09(-173717091, 0);
            2Vu r80 = L7B.A03(r89, objArr, 4);
            r89.A09(-173717090, 0);
            2Vu r79 = L7B.A03(r89, objArr, 3);
            r89.A09(-173717089, 0);
            2Vu r37 = Fv5.A0I(r89, L75.A04(163), objArr);
            r89.A09(-173717088, 0);
            2Vu r45 = L7B.A03(r89, objArr, 0);
            r89.A09(-173717087, 0);
            2Vu r46 = L7B.A03(r89, objArr, 1);
            r89.A09(-173717086, 0);
            2Vu r10 = Fv5.A0I(r89, L75.A04(167), objArr);
            r89.A09(-173717085, 0);
            Object objA02 = L75.A02(r89, new Object[0], 168);
            r89.A07();
            r89.A09(-173717084, 0);
            Object objA03 = L75.A02(r89, new Object[0], 165);
            r89.A07();
            r89.A09(-1090262508, 0);
            Object objA04 = L75.A02(r89, new Object[0], 166);
            r89.A07();
            r89.A09(-1090262507, 0);
            Object objA05 = L75.A02(r89, new Object[0], 164);
            r89.A07();
            r89.A09(-1090262506, 0);
            Object objA06 = L75.A02(r89, new Object[0], 169);
            r89.A07();
            r89.A09(-1090262505, 0);
            2Vu r82 = L7B.A03(r89, objArr, 5);
            r89.A09(-1090262504, 0);
            int iA03 = Fv8.A03(r89, C6559NMh.A02(r40, 23), new Object[]{r40.getValue()});
            C2524Lds c2524Lds = this.A0D;
            boolean z8 = c2524Lds.A0A;
            if (z8) {
                z = this.A0P;
            }
            r89.A09(-1090262503, 0);
            XbU xbU = (XbU) 2Gp.A00(r89, new Vum(57), new Object[0]);
            r89.A07();
            r89.A09(-1090262502, 0);
            H7X h7x = (H7X) 2Gp.A00(r89, C6559NMh.A02(r89, 20), new Object[0]);
            r89.A07();
            Fy1 fy1 = new Fy1(h7x, r46, 147);
            ViewTreeObserverOnGlobalLayoutListenerC5459MqE viewTreeObserverOnGlobalLayoutListenerC5459MqE = Build.VERSION.SDK_INT <= 34 ? new ViewTreeObserverOnGlobalLayoutListenerC5459MqE(fy1, 1) : null;
            C6611NOi c6611NOiA03 = C6611NOi.A03(viewTreeObserverOnGlobalLayoutListenerC5459MqE, 1);
            1PS r15 = r89.A0D;
            Activity activityA00 = 1QE.A00(r15.A0B);
            r89.A09(-1090262501, 0);
            Boolean boolValueOf = Boolean.valueOf(z8);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            2Vw.A00(r89, new C6527NLb(3, activityA00, viewTreeObserverOnGlobalLayoutListenerC5459MqE, r45, this, fy1, c6611NOiA03, z), new Object[]{boolValueOf, activityA00, boolValueOf2});
            boolean zA1W = Fv8.A1W(r89, r45);
            boolean z9 = !zA1W;
            Boolean bool = (Boolean) r10.getValue();
            boolean zBooleanValue = bool.booleanValue();
            boolean z10 = c2524Lds.A09;
            boolean z11 = (z10 || (z && zBooleanValue)) ? false : true;
            if (z8) {
                z2 = z;
            }
            r89.A09(-1090262500, 0);
            Function1 function1A0r = Fv4.A0r(r89, C6611NOi.A03(r10, 3));
            r89.A09(-1090262499, 0);
            Function0 function0A11 = Fv3.A11(r89, C6559NMh.A02(this, 19));
            r89.A09(-1090262477, 0);
            Function1 function1A0r2 = Fv4.A0r(r89, C6611NOi.A03(this, 2));
            Function0 function0 = null;
            if (z) {
                function0 = function0A11;
            }
            r89.A09(-1090262476, 0);
            MLV mlv = (MLV) 2Gp.A00(r89, new C6554NMc(13, objA05, objA04, objA06, function0, objA02), new Object[]{objA02, objA04, objA05, objA06, function0});
            r89.A07();
            r89.A09(-1090262475, 0);
            2Vw.A00(r89, new C6523NKx(r10, 2, zBooleanValue, z), new Object[]{boolValueOf2, bool});
            r89.A07();
            if (this.A0F == null && this.A0B == null && !this.A0N) {
                z3 = this.A0D.A0A ? false : true;
            }
            boolean zA1U = 001.A1U(this.A0E);
            FbUserSession fbUserSession = this.A07;
            boolean z12 = this.A0N;
            String strA0I = 2ZT.A0I(r89, z12 ? 2132033219 : 2132033302);
            MigColorScheme migColorScheme = this.A0A;
            boolean z13 = this.A0O;
            190.A03(98853);
            if (18k.A09(18k.A0X(this.A07, 0), 72621351448543902L) != 2) {
                z4 = A04(r89) ? false : true;
            }
            190.A03(98853);
            boolean zA0q = 002.A0q(18k.A09(18k.A0X(this.A07, 0), 72621351448543902L), 3);
            List list = this.A0K;
            boolean zA05 = A05(r40, list);
            InterfaceC6744NTn interfaceC6744NTn = this.A0G;
            csz.A0n(fbUserSession);
            csz.A0f(migColorScheme);
            csz.A0k(interfaceC6744NTn);
            C3120Lnw c3120Lnw = new C3120Lnw();
            c3120Lnw.A00 = fbUserSession;
            c3120Lnw.A03 = strA0I;
            c3120Lnw.A01 = migColorScheme;
            c3120Lnw.A06 = z13;
            c3120Lnw.A07 = zA0q;
            c3120Lnw.A08 = z4;
            c3120Lnw.A05 = zA05;
            c3120Lnw.A02 = interfaceC6744NTn;
            c3120Lnw.A09 = true;
            c3120Lnw.A04 = z10;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strA0x = zA1U ? Fv3.A0x(r40) : this.A0J;
            19I r48 = 1DJ.A01(fbUserSession, 131444);
            r89.A09(-1090262474, 0);
            MusicData musicData = this.A0F;
            C2408LbV c2408LbV = (C2408LbV) 2Gp.A00(r89, new C6553NMb(r48, this, strA0x, 9), new Object[]{strA0x, musicData});
            r89.A07();
            User user = (User) 4HW.A0s(134);
            19I r78 = 1DJ.A01(fbUserSession, 131445);
            GIFMetadata gIFMetadata = this.A0B;
            if (gIFMetadata != null && user != null) {
                gbB = new Gaf(fbUserSession, (1Jx) null, migColorScheme, gIFMetadata, (InterfaceC6737NTf) null, interfaceC6744NTn, user, (Integer) null, (String) null);
            } else if (!z8 || user == null) {
                4a2 r0 = (4a2) 1DJ.A06(fbUserSession, 131106);
                18w r47 = 18w.A00(98853);
                if (z12) {
                    iA00 = 2132033225;
                } else {
                    csz.A0a(r47.get());
                    FbUserSession fbUserSession2 = r0.A01;
                    if (18k.A1Y(1B2.A06(), 72339876476424624L)) {
                        ArrayList arrayListA0C = 3Bc.A0C(new Integer[]{2132033195, 2132033188, 2132033183, 2132033186, 2132033197});
                        csz.A0a(r47.get());
                        if (23E.A04(fbUserSession2)) {
                            001.A1M(arrayListA0C, 2132033193);
                        }
                        iA00 = 001.A00(QJb.A0w(arrayListA0C, 1KD.A00));
                    } else {
                        iA00 = 2132033201;
                    }
                }
                String strA0M = r15.A0M(iA00);
                1Pz r1 = this.A09;
                float f = this.A00;
                18w r5 = 18w.A00(98853);
                if (this.A0N) {
                    r55 = null;
                } else {
                    r5.get();
                    FbUserSession fbUserSession3 = this.A07;
                    if (23E.A02(fbUserSession3)) {
                        r5.get();
                        if (18k.A1Y(1B2.A06(), 72339876471968154L)) {
                            4a3 r6 = (4a3) 1DJ.A06(fbUserSession3, 114723);
                            MusicData musicData2 = this.A0F;
                            if (musicData2 != null) {
                                noteTypeEnum = NoteTypeEnum.A04;
                            } else {
                                noteTypeEnum = this.A0B != null ? NoteTypeEnum.A02 : NoteTypeEnum.A08;
                            }
                            if (musicData2 == null || (str2 = musicData2.A0C) == null) {
                                str2 = "";
                            }
                            r55 = r6.A01(noteTypeEnum, strA0x, str2);
                        } else {
                            r55 = null;
                        }
                    } else {
                        r55 = null;
                    }
                }
                if (!4HX.A1X(r80)) {
                    Object value = r79.getValue();
                    MusicData musicData3 = this.A0F;
                    if (musicData3 != null && !musicData3.equals(value)) {
                        190.A03(98853);
                        z5 = 18k.A1Y(18k.A0X(this.A07, 0), 72344828567372976L);
                    }
                }
                19I.A0H(r78);
                if (!z5) {
                    notePresentation = null;
                } else if (c2408LbV == null || (notePresentation = c2408LbV.A01) == null) {
                    MusicData musicData4 = this.A0F;
                    List list2 = musicData4 != null ? musicData4.A0D : null;
                    InterfaceC6744NTn interfaceC6744NTn2 = this.A0G;
                    18w r13 = 18w.A00(98853);
                    if (list2 == null || (str = (String) QJb.A0y(list2)) == null || str.length() == 0) {
                        notePresentation = null;
                    } else {
                        try {
                            int color = MaterialYouTheme.parseColor(str.charAt(0) == '#' ? str : 0SF.A0b("#", str));
                            r13.get();
                            if (23E.A03(this.A07)) {
                                if (!C5018MfR.A01(color)) {
                                    float[] fArr = new float[3];
                                    Color.colorToHSV(color, fArr);
                                    float fMax = fArr[2];
                                    int iHSVToColor = color;
                                    while (fMax > 0.0f && !C5018MfR.A01(iHSVToColor)) {
                                        fMax = Math.max(0.0f, fMax - 0.05f);
                                        fArr[2] = fMax;
                                        iHSVToColor = Color.HSVToColor(Color.alpha(color), fArr);
                                    }
                                    color = iHSVToColor;
                                }
                                notePresentation = new NotePresentation(new NoteBubbleStyle(Integer.valueOf(this.A0A.DYa()), (Integer) null, Collections.singletonList(Integer.valueOf(color))), 8dc.A02, (NotePresentationDecoration) null, (NotePresentationDecoration) null, (NoteUserProfileStyle) null, (String) null);
                                interfaceC6744NTn2.Eqz(notePresentation);
                                4aA.A03(MHC.ALBUM_ART_COLOR, (MHY) null, (2lG) null, this.A05, this.A06, 2bM.A0s, 2bQ.A0Y, this.A0C, (Long) null, (Long) null, (Long) null);
                            } else {
                                notePresentation = null;
                            }
                        } catch (Exception e) {
                            0sS.A0H(7Bq.A00(903), 0SF.A0b(7Bq.A00(800), str), e);
                        }
                    }
                }
                boolean z14 = c2524Lds.A08;
                InputFilter inputFilter = this.A02;
                TextWatcher textWatcher = this.A03;
                C6611NOi c6611NOiA04 = C6611NOi.A03(this, 4);
                C6616NOn c6616NOnA02 = C6616NOn.A02(r40, this, 138);
                C6559NMh c6559NMhA03 = C6559NMh.A02(this, 22);
                C6554NMc c6554NMc = new C6554NMc(14, c2408LbV, r48, this, r80, r82);
                if (this.A0F == null && !this.A0N) {
                    z6 = 4HX.A1X(r80);
                }
                gbB = new GbB(inputFilter, textWatcher, fbUserSession, r1, migColorScheme, r55, musicData, notePresentation, interfaceC6744NTn, strA0x, strA0M, c6559NMhA03, c6554NMc, c6611NOiA04, c6616NOnA02, f, zA1U, z14, z6);
            } else {
                Object obj = null;
                Object obj2 = null;
                Object obj3 = null;
                if (z) {
                    obj = objA04;
                    obj2 = objA05;
                    obj3 = objA06;
                }
                csz.A0q(list, 3);
                gbB = new GSo();
                ((GSo) gbB).A00 = fbUserSession;
                ((GSo) gbB).A01 = migColorScheme;
                ((GSo) gbB).A03 = user;
                ((GSo) gbB).A07 = list;
                ((GSo) gbB).A02 = interfaceC6744NTn;
                ((GSo) gbB).A08 = zA1W;
                ((GSo) gbB).A09 = z;
                ((GSo) gbB).A05 = obj;
                ((GSo) gbB).A04 = obj2;
                ((GSo) gbB).A06 = obj3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            r89.A09(-1090262473, 0);
            2Vw.A00(r89, new C1633L8a(6, r37, r48, c2408LbV, r78, r79, r80, this, r82), new Object[]{musicData, c2408LbV});
            if (!csz.areEqual(c2408LbV, Fv4.A0i(r89, r37))) {
                r37.A02(c2408LbV);
                if (c2408LbV != null) {
                    4aA.A02(MHC.EASTER_EGG, (MHY) null, (2lG) null, this.A05, (JH0) null, this.A06, 2bL.A0N, 2bM.A0s, 2bQ.A0Y, this.A0C, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, String.valueOf(c2408LbV.A00));
                }
                interfaceC6744NTn.Eb5(c2408LbV);
                if (c2408LbV != null) {
                    r80.A00();
                }
            }
            4aA r14 = this.A0C;
            csz.A0q(r14, 4);
            C3348Lrc c3348Lrc = new C3348Lrc();
            c3348Lrc.A00 = fbUserSession;
            c3348Lrc.A01 = migColorScheme;
            c3348Lrc.A03 = c2524Lds;
            c3348Lrc.A04 = interfaceC6744NTn;
            c3348Lrc.A02 = r14;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C6559NMh c6559NMhA04 = C6559NMh.A02(this, 18);
            2Qs r11 = 2Qs.A02;
            1Jx c3085LnN = new C3085LnN();
            c3085LnN.A01 = fbUserSession;
            c3085LnN.A03 = migColorScheme;
            c3085LnN.A05 = c2524Lds;
            c3085LnN.A06 = c6559NMhA04;
            c3085LnN.A04 = r14;
            c3085LnN.A00 = 0.0f;
            c3085LnN.A02 = r11;
            c3085LnN.A07 = z8;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            20X r7 = 1Rt.A02;
            1Rt r38 = 20Y.A0c(2Jv.A03(C6611NOi.A01(20Y.A0b(Fv5.A0X(r7, migColorScheme), true), this, 0)), false);
            if (z) {
                r38 = 20Y.A0B(2H1.A00(r38));
            }
            if (mlv != null) {
                r38 = 20Y.A0W(20Y.A0U(r38, L8W.A03(mlv, 162)), L8W.A03(mlv, 163));
            }
            if (z) {
                r38 = Fv8.A0X(r38, 8fz.A04, new Y4e(objA02, objA03, objA04), new Object[]{objA02, objA03, objA04}, L75.A04(161));
            }
            2JR r73 = 2JR.A08;
            ArrayList arrayListA0z = 001.A0z();
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r49 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            if (z) {
                r49 = 20Y.A0c(2H1.A0C(r49, 2J6.A0c(200.0f)), false);
            }
            ArrayList arrayListA0w = 18l.A0w(c3120Lnw);
            if (!z) {
                if (this.A0D.A0B && !4HX.A1X(r26)) {
                    H4O h4o = new H4O(r26);
                    ArrayList arrayListA0z2 = 001.A0z();
                    1Rt r53 = 5H5.A01(A0Q, 2H1.A02(r7));
                    ArrayList arrayListA0z3 = 001.A0z();
                    String strA0I2 = 2ZT.A0I(r89, 2132021854);
                    String strA0I3 = 2ZT.A0I(r89, 2132021853);
                    MigColorScheme migColorScheme2 = this.A0A;
                    csz.A0q(migColorScheme2, 3);
                    GQ3 gq3 = new GQ3();
                    gq3.A00 = fbUserSession;
                    gq3.A04 = strA0I2;
                    gq3.A03 = strA0I3;
                    gq3.A01 = migColorScheme2;
                    gq3.A02 = h4o;
                    gq3.A05 = true;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z3.add(gq3);
                    arrayListA0z2.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                    arrayListA0w.add(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                }
                if (this.A0D.A0A && z9) {
                    FbUserSession fbUserSession4 = this.A07;
                    MigColorScheme migColorScheme3 = this.A0A;
                    csz.A0q(fbUserSession4, 0);
                    csz.A0q(migColorScheme3, 1);
                    C2679Lgp c2679Lgp = new C2679Lgp();
                    c2679Lgp.A00 = fbUserSession4;
                    c2679Lgp.A01 = migColorScheme3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0w.add(c2679Lgp);
                }
            }
            1Rt r8 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            if (z) {
                r8 = 20Y.A0B(20Y.A0R(20Y.A0c(r8, false), objA03));
            }
            2JR r58 = 2JR.A03;
            ArrayList arrayListA0w2 = 18l.A0w(gbB);
            if (zA1U && this.A0B == null && !this.A0D.A0A && C3315Lr5.A03(this.A07, iA03)) {
                int i = this.A01;
                C3315Lr5 c3315Lr5 = new C3315Lr5();
                c3315Lr5.A02 = fbUserSession;
                c3315Lr5.A03 = migColorScheme;
                c3315Lr5.A01 = iA03;
                c3315Lr5.A00 = i;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0w2.add(c3315Lr5);
            }
            if (z3) {
                arrayListA0w2.add(c3348Lrc);
            }
            arrayListA0w.add(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r58, (5tT) null, (String) null, arrayListA0w2, false));
            arrayListA0z.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false));
            if (z10) {
                1Rt r60 = Fv6.A0M(r7, 2J6.A0Z());
                ArrayList arrayListA0z4 = 001.A0z();
                C2941Ll3 c2941Ll3 = this.A08;
                if (c2941Ll3 == null) {
                    MigColorScheme migColorScheme4 = this.A0A;
                    C2524Lds c2524Lds2 = this.A0D;
                    NotesAudienceControlType notesAudienceControlType = c2524Lds2.A03;
                    String str3 = c2524Lds2.A05;
                    String str4 = c2524Lds2.A04;
                    C6559NMh c6559NMhA05 = C6559NMh.A02(this, 14);
                    csz.A0q(migColorScheme4, 0);
                    c2941Ll3 = new C2941Ll3();
                    c2941Ll3.A00 = migColorScheme4;
                    c2941Ll3.A01 = notesAudienceControlType;
                    c2941Ll3.A03 = str3;
                    c2941Ll3.A02 = str4;
                    c2941Ll3.A04 = c6559NMhA05;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                arrayListA0z4.add(c2941Ll3);
                arrayListA0z.add(new 2IP(r60, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            } else if (this.A0F == null && this.A0B == null && !this.A0N && !this.A0D.A0A) {
                190.A03(98853);
                if (18k.A1Y(18k.A0X(this.A07, 0), 72339876473344415L)) {
                    1Rt r61 = 2H1.A0L(2H1.A09(r7, 2J6.A0N()), Fv8.A0l());
                    ArrayList arrayListA0z5 = 001.A0z();
                    MigColorScheme migColorScheme5 = this.A0A;
                    FbUserSession fbUserSession5 = this.A07;
                    LifecycleCoroutineScope lifecycleCoroutineScope = this.A04;
                    C2524Lds c2524Lds3 = this.A0D;
                    8eU r16 = c2524Lds3.A01;
                    2lG r9 = c2524Lds3.A00;
                    L8W l8wA03 = L8W.A03(this, 164);
                    csz.A0q(migColorScheme5, 0);
                    csz.A0q(fbUserSession5, 1);
                    csz.A0q(lifecycleCoroutineScope, 2);
                    GQ1 gq1 = new GQ1();
                    gq1.A04 = migColorScheme5;
                    gq1.A03 = fbUserSession5;
                    gq1.A00 = lifecycleCoroutineScope;
                    gq1.A02 = r16;
                    gq1.A01 = r9;
                    gq1.A05 = l8wA03;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z5.add(gq1);
                    arrayListA0z.add(new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                }
            }
            if (A04(r89)) {
                boolean z15 = z && !z10;
                1Rt r63 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0z6 = 001.A0z();
                1Jx r2 = A03(c3085LnN, z11, z15);
                if (r2 != null) {
                    arrayListA0z6.add(r2);
                }
                2JS r57 = 2JS.A07;
                1Rt r52 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, ANR.A0i());
                ArrayList arrayListA0z7 = 001.A0z();
                FbUserSession fbUserSession6 = this.A07;
                boolean zA06 = A05(r40, list);
                MigColorScheme migColorScheme6 = this.A0A;
                C6559NMh c6559NMhA06 = C6559NMh.A02(this, 15);
                4HX.A1O(fbUserSession6, migColorScheme6, c6559NMhA06);
                C2862Ljm c2862Ljm = new C2862Ljm();
                c2862Ljm.A00 = fbUserSession6;
                c2862Ljm.A03 = zA06;
                c2862Ljm.A01 = migColorScheme6;
                c2862Ljm.A02 = c6559NMhA06;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z7.add(c2862Ljm);
                arrayListA0z6.add(new 2JV(r52, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r57, r58, (5tT) null, (String) null, arrayListA0z7, false));
                arrayListA0z.add(new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            } else {
                190.A03(98853);
                if (18k.A09(18k.A0X(this.A07, 0), 72621351448543902L) == 2) {
                    if (z) {
                        z7 = z10 ? false : true;
                    }
                    FbUserSession fbUserSession7 = this.A07;
                    MigColorScheme migColorScheme7 = this.A0A;
                    C2524Lds c2524Lds4 = this.A0D;
                    C6559NMh c6559NMhA07 = C6559NMh.A02(this, 17);
                    4aA r3 = this.A0C;
                    2Qs r4 = 2Qs.A08;
                    csz.A0q(fbUserSession7, 0);
                    csz.A0q(migColorScheme7, 1);
                    csz.A0q(c2524Lds4, 2);
                    csz.A0q(r3, 4);
                    C3085LnN c3085LnN2 = new C3085LnN();
                    c3085LnN2.A01 = fbUserSession7;
                    c3085LnN2.A03 = migColorScheme7;
                    c3085LnN2.A05 = c2524Lds4;
                    c3085LnN2.A06 = c6559NMhA07;
                    c3085LnN2.A04 = r3;
                    c3085LnN2.A00 = 1.0f;
                    c3085LnN2.A02 = r4;
                    c3085LnN2.A07 = false;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    2JS r59 = 2JS.A04;
                    Float fA0i = ANR.A0i();
                    1Rt r12 = 2QL.A0Q(r7, (1S9) null, (Float) null, fA0i, (Float) null);
                    long jA0G = 2J6.A0G();
                    1Rt r54 = Fv6.A0M(r12, jA0G);
                    ArrayList arrayListA0z8 = 001.A0z();
                    1Jx r17 = A03(c3085LnN2, z11, z7);
                    if (r17 != null) {
                        arrayListA0z8.add(r17);
                    }
                    1Rt r23 = Fv6.A0L(2QL.A0Q(r7, (1S9) null, (Float) null, fA0i, (Float) null), jA0G);
                    ArrayList arrayListA0z9 = 001.A0z();
                    boolean zA07 = A05(r40, list);
                    C6559NMh c6559NMhA08 = C6559NMh.A02(this, 16);
                    4HX.A1O(fbUserSession7, migColorScheme7, c6559NMhA08);
                    C2862Ljm c2862Ljm2 = new C2862Ljm();
                    c2862Ljm2.A00 = fbUserSession7;
                    c2862Ljm2.A03 = zA07;
                    c2862Ljm2.A01 = migColorScheme7;
                    c2862Ljm2.A02 = c6559NMhA08;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z9.add(c2862Ljm2);
                    arrayListA0z8.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r59, r58, (5tT) null, (String) null, arrayListA0z9, false));
                    arrayListA0z.add(new 2JV(r54, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r59, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                } else if (z2) {
                    1Jx r18 = A03(c3085LnN, z11, z && !z10);
                    if (r18 != null) {
                        arrayListA0z.add(r18);
                    }
                }
            }
            if (z8) {
                1Jx r19 = z10 ? null : c3085LnN;
                GwK gwK = this.A0H;
                csz.A0l(function1A0r);
                csz.A0m(objA02);
                C3164Loe c3164Loe = new C3164Loe();
                c3164Loe.A00 = fbUserSession;
                c3164Loe.A05 = migColorScheme;
                c3164Loe.A07 = interfaceC6744NTn;
                c3164Loe.A02 = r45;
                c3164Loe.A03 = r46;
                c3164Loe.A0A = fy1;
                c3164Loe.A01 = r19;
                c3164Loe.A06 = c2524Lds;
                c3164Loe.A0C = function1A0r;
                c3164Loe.A09 = objA02;
                c3164Loe.A04 = xbU;
                c3164Loe.A0D = z;
                c3164Loe.A0B = function1A0r2;
                c3164Loe.A08 = gwK;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3164Loe);
            }
            List list3 = this.A0D.A06;
            if (list3 != null && !list3.isEmpty()) {
                1Rt r20 = 2QL.A08(2QL.A06(r7), Fv8.A0o());
                ArrayList arrayListA0z10 = 001.A0z();
                FbUserSession fbUserSession8 = this.A07;
                MigColorScheme migColorScheme8 = this.A0A;
                L8W l8wA04 = L8W.A03(this, 165);
                L8W l8wA05 = L8W.A03(this, 166);
                csz.A0q(fbUserSession8, 0);
                csz.A0q(migColorScheme8, 1);
                C3000Lm0 c3000Lm0 = new C3000Lm0();
                c3000Lm0.A00 = fbUserSession8;
                c3000Lm0.A01 = migColorScheme8;
                c3000Lm0.A03 = list3;
                c3000Lm0.A05 = l8wA04;
                c3000Lm0.A04 = l8wA05;
                c3000Lm0.A02 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z10.add(c3000Lm0);
                arrayListA0z.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
            }
            return new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r73, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r89.A07();
            throw th;
        }
    }
}
