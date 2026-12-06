package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHd extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHd(StatusComposerViewModel statusComposerViewModel, String str, 5Bx r4, boolean z) {
        super(2, r4);
        this.$t = 2;
        this.A04 = z;
        this.A02 = statusComposerViewModel;
        this.A03 = str;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        boolean z;
        Object obj2;
        Object obj3;
        String str;
        int i;
        switch (this.$t) {
            case 0:
                obj2 = this.A02;
                str = this.A03;
                obj3 = this.A01;
                z = this.A04;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A02;
                obj3 = this.A01;
                z = this.A04;
                str = this.A03;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new NHd((StatusComposerViewModel) this.A02, this.A03, r12, this.A04);
            case 3:
                z = this.A04;
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 3;
                break;
            default:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                z = this.A04;
                i = 4;
                break;
        }
        return new NHd(obj3, obj2, str, r12, i, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:105:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:111:0x01da A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01e1 A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01ed A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01f5 A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0179 A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0181 A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0190  */
    /* JADX WARN: Code duplicated, block: B:89:0x0193 A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0196 A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01a2 A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01b2 A[Catch: Exception -> 0x021b, CancellationException -> 0x023a, LOOP:2: B:94:0x01ac->B:96:0x01b2, LOOP_END, TryCatch #3 {CancellationException -> 0x023a, Exception -> 0x021b, blocks: (B:79:0x0161, B:81:0x016d, B:83:0x0179, B:84:0x0180, B:85:0x0181, B:89:0x0193, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b2, B:97:0x01b6, B:99:0x01be, B:101:0x01c2, B:103:0x01c6, B:107:0x01ce, B:109:0x01d4, B:111:0x01da, B:113:0x01e1, B:115:0x01ed, B:116:0x01f4, B:117:0x01f5, B:119:0x0203, B:121:0x0215, B:71:0x0135, B:72:0x0138, B:78:0x015f, B:123:0x021a, B:66:0x0126, B:68:0x012a, B:76:0x0159, B:77:0x015c, B:73:0x013c), top: B:139:0x011a, inners: #4 }] */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0201, code lost:
    
        if (r4.A0G(r1, (X.0ry) X.19I.A0F(r2.A0g)) == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d0, code lost:
    
        if (r15 == r2) goto L40;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0181, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NHd.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHd(Object obj, Object obj2, String str, 5Bx r5, int i, boolean z) {
        super(2, r5);
        this.$t = i;
        this.A04 = z;
        this.A02 = obj2;
        this.A01 = obj;
        this.A03 = str;
    }
}
