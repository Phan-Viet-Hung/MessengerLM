package com.meta.metaai.imagine.unifiedintent;

import X.04M;
import X.18k;
import X.1G9;
import X.1GE;
import X.1HI;
import X.39B;
import X.5Bx;
import X.5Jf;
import X.AbstractC1600L6t;
import X.AbstractC5322MmR;
import X.C4421MOw;
import X.C5081Mge;
import X.C5084Mgi;
import X.C5108Mh8;
import X.C5140Mhf;
import X.C5318MmN;
import X.C5344Mmo;
import X.C6558NMg;
import X.C6613NOk;
import X.InterfaceC6711NSf;
import X.MC5;
import X.NIA;
import X.QJa;
import X.QJb;
import X.Vuz;
import X.Yoq;
import X.fum;
import X.iN6;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.SystemClock;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.imagine.unifiedintent.FaceSwapManager$detectFaces$2", f = "FaceSwapManager.kt", l = {396, 421, 471}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class FaceSwapManager$detectFaces$2 extends Vuz implements fum {
    public final /* synthetic */ InterfaceC6711NSf $det;
    public final /* synthetic */ ImagineEditCanvasRepository $repo;
    public final /* synthetic */ boolean $silent;
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ C5084Mgi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceSwapManager$detectFaces$2(InterfaceC6711NSf interfaceC6711NSf, ImagineEditCanvasRepository imagineEditCanvasRepository, C5084Mgi c5084Mgi, 5Bx r5, boolean z) {
        super(2, r5);
        this.this$0 = c5084Mgi;
        this.$repo = imagineEditCanvasRepository;
        this.$silent = z;
        this.$det = interfaceC6711NSf;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        C5084Mgi c5084Mgi = this.this$0;
        return new FaceSwapManager$detectFaces$2(this.$det, this.$repo, c5084Mgi, r8, this.$silent);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0253 A[Catch: Exception -> 0x02d4, TryCatch #0 {Exception -> 0x02d4, blocks: (B:95:0x01e0, B:96:0x01e3, B:98:0x01e7, B:100:0x01ef, B:101:0x01f7, B:103:0x01fd, B:104:0x0214, B:105:0x0218, B:107:0x0233, B:109:0x0239, B:110:0x0253, B:111:0x0257, B:113:0x026b, B:115:0x0271, B:116:0x0283, B:118:0x0287, B:120:0x028d, B:122:0x0293, B:11:0x0022, B:64:0x0102, B:66:0x010a, B:68:0x010e, B:69:0x0110, B:71:0x0118, B:74:0x011f, B:75:0x0130, B:77:0x0143, B:81:0x0153, B:83:0x0159, B:84:0x015d, B:88:0x016e, B:90:0x0179, B:92:0x01c7, B:89:0x0177, B:123:0x029f, B:124:0x02a3, B:126:0x02b7, B:128:0x02bb, B:130:0x02c1, B:132:0x02c7, B:133:0x02d1, B:16:0x0047, B:17:0x004a, B:19:0x0058, B:34:0x007a, B:36:0x0080, B:38:0x008c, B:41:0x0092, B:45:0x009c, B:51:0x00b1, B:52:0x00b7, B:54:0x00bf, B:46:0x00a1, B:48:0x00a9, B:55:0x00c5, B:58:0x00cb, B:60:0x00ec, B:23:0x0061, B:25:0x0069, B:27:0x006d, B:13:0x002a), top: B:154:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0271 A[Catch: Exception -> 0x02d4, TryCatch #0 {Exception -> 0x02d4, blocks: (B:95:0x01e0, B:96:0x01e3, B:98:0x01e7, B:100:0x01ef, B:101:0x01f7, B:103:0x01fd, B:104:0x0214, B:105:0x0218, B:107:0x0233, B:109:0x0239, B:110:0x0253, B:111:0x0257, B:113:0x026b, B:115:0x0271, B:116:0x0283, B:118:0x0287, B:120:0x028d, B:122:0x0293, B:11:0x0022, B:64:0x0102, B:66:0x010a, B:68:0x010e, B:69:0x0110, B:71:0x0118, B:74:0x011f, B:75:0x0130, B:77:0x0143, B:81:0x0153, B:83:0x0159, B:84:0x015d, B:88:0x016e, B:90:0x0179, B:92:0x01c7, B:89:0x0177, B:123:0x029f, B:124:0x02a3, B:126:0x02b7, B:128:0x02bb, B:130:0x02c1, B:132:0x02c7, B:133:0x02d1, B:16:0x0047, B:17:0x004a, B:19:0x0058, B:34:0x007a, B:36:0x0080, B:38:0x008c, B:41:0x0092, B:45:0x009c, B:51:0x00b1, B:52:0x00b7, B:54:0x00bf, B:46:0x00a1, B:48:0x00a9, B:55:0x00c5, B:58:0x00cb, B:60:0x00ec, B:23:0x0061, B:25:0x0069, B:27:0x006d, B:13:0x002a), top: B:154:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0287 A[Catch: Exception -> 0x02d4, TryCatch #0 {Exception -> 0x02d4, blocks: (B:95:0x01e0, B:96:0x01e3, B:98:0x01e7, B:100:0x01ef, B:101:0x01f7, B:103:0x01fd, B:104:0x0214, B:105:0x0218, B:107:0x0233, B:109:0x0239, B:110:0x0253, B:111:0x0257, B:113:0x026b, B:115:0x0271, B:116:0x0283, B:118:0x0287, B:120:0x028d, B:122:0x0293, B:11:0x0022, B:64:0x0102, B:66:0x010a, B:68:0x010e, B:69:0x0110, B:71:0x0118, B:74:0x011f, B:75:0x0130, B:77:0x0143, B:81:0x0153, B:83:0x0159, B:84:0x015d, B:88:0x016e, B:90:0x0179, B:92:0x01c7, B:89:0x0177, B:123:0x029f, B:124:0x02a3, B:126:0x02b7, B:128:0x02bb, B:130:0x02c1, B:132:0x02c7, B:133:0x02d1, B:16:0x0047, B:17:0x004a, B:19:0x0058, B:34:0x007a, B:36:0x0080, B:38:0x008c, B:41:0x0092, B:45:0x009c, B:51:0x00b1, B:52:0x00b7, B:54:0x00bf, B:46:0x00a1, B:48:0x00a9, B:55:0x00c5, B:58:0x00cb, B:60:0x00ec, B:23:0x0061, B:25:0x0069, B:27:0x006d, B:13:0x002a), top: B:154:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02bb A[Catch: Exception -> 0x02d4, TryCatch #0 {Exception -> 0x02d4, blocks: (B:95:0x01e0, B:96:0x01e3, B:98:0x01e7, B:100:0x01ef, B:101:0x01f7, B:103:0x01fd, B:104:0x0214, B:105:0x0218, B:107:0x0233, B:109:0x0239, B:110:0x0253, B:111:0x0257, B:113:0x026b, B:115:0x0271, B:116:0x0283, B:118:0x0287, B:120:0x028d, B:122:0x0293, B:11:0x0022, B:64:0x0102, B:66:0x010a, B:68:0x010e, B:69:0x0110, B:71:0x0118, B:74:0x011f, B:75:0x0130, B:77:0x0143, B:81:0x0153, B:83:0x0159, B:84:0x015d, B:88:0x016e, B:90:0x0179, B:92:0x01c7, B:89:0x0177, B:123:0x029f, B:124:0x02a3, B:126:0x02b7, B:128:0x02bb, B:130:0x02c1, B:132:0x02c7, B:133:0x02d1, B:16:0x0047, B:17:0x004a, B:19:0x0058, B:34:0x007a, B:36:0x0080, B:38:0x008c, B:41:0x0092, B:45:0x009c, B:51:0x00b1, B:52:0x00b7, B:54:0x00bf, B:46:0x00a1, B:48:0x00a9, B:55:0x00c5, B:58:0x00cb, B:60:0x00ec, B:23:0x0061, B:25:0x0069, B:27:0x006d, B:13:0x002a), top: B:154:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[Catch: Exception -> 0x02d4, TryCatch #0 {Exception -> 0x02d4, blocks: (B:95:0x01e0, B:96:0x01e3, B:98:0x01e7, B:100:0x01ef, B:101:0x01f7, B:103:0x01fd, B:104:0x0214, B:105:0x0218, B:107:0x0233, B:109:0x0239, B:110:0x0253, B:111:0x0257, B:113:0x026b, B:115:0x0271, B:116:0x0283, B:118:0x0287, B:120:0x028d, B:122:0x0293, B:11:0x0022, B:64:0x0102, B:66:0x010a, B:68:0x010e, B:69:0x0110, B:71:0x0118, B:74:0x011f, B:75:0x0130, B:77:0x0143, B:81:0x0153, B:83:0x0159, B:84:0x015d, B:88:0x016e, B:90:0x0179, B:92:0x01c7, B:89:0x0177, B:123:0x029f, B:124:0x02a3, B:126:0x02b7, B:128:0x02bb, B:130:0x02c1, B:132:0x02c7, B:133:0x02d1, B:16:0x0047, B:17:0x004a, B:19:0x0058, B:34:0x007a, B:36:0x0080, B:38:0x008c, B:41:0x0092, B:45:0x009c, B:51:0x00b1, B:52:0x00b7, B:54:0x00bf, B:46:0x00a1, B:48:0x00a9, B:55:0x00c5, B:58:0x00cb, B:60:0x00ec, B:23:0x0061, B:25:0x0069, B:27:0x006d, B:13:0x002a), top: B:154:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[Catch: Exception -> 0x02d4, TryCatch #0 {Exception -> 0x02d4, blocks: (B:95:0x01e0, B:96:0x01e3, B:98:0x01e7, B:100:0x01ef, B:101:0x01f7, B:103:0x01fd, B:104:0x0214, B:105:0x0218, B:107:0x0233, B:109:0x0239, B:110:0x0253, B:111:0x0257, B:113:0x026b, B:115:0x0271, B:116:0x0283, B:118:0x0287, B:120:0x028d, B:122:0x0293, B:11:0x0022, B:64:0x0102, B:66:0x010a, B:68:0x010e, B:69:0x0110, B:71:0x0118, B:74:0x011f, B:75:0x0130, B:77:0x0143, B:81:0x0153, B:83:0x0159, B:84:0x015d, B:88:0x016e, B:90:0x0179, B:92:0x01c7, B:89:0x0177, B:123:0x029f, B:124:0x02a3, B:126:0x02b7, B:128:0x02bb, B:130:0x02c1, B:132:0x02c7, B:133:0x02d1, B:16:0x0047, B:17:0x004a, B:19:0x0058, B:34:0x007a, B:36:0x0080, B:38:0x008c, B:41:0x0092, B:45:0x009c, B:51:0x00b1, B:52:0x00b7, B:54:0x00bf, B:46:0x00a1, B:48:0x00a9, B:55:0x00c5, B:58:0x00cb, B:60:0x00ec, B:23:0x0061, B:25:0x0069, B:27:0x006d, B:13:0x002a), top: B:154:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006d A[Catch: Exception -> 0x02d4, TryCatch #0 {Exception -> 0x02d4, blocks: (B:95:0x01e0, B:96:0x01e3, B:98:0x01e7, B:100:0x01ef, B:101:0x01f7, B:103:0x01fd, B:104:0x0214, B:105:0x0218, B:107:0x0233, B:109:0x0239, B:110:0x0253, B:111:0x0257, B:113:0x026b, B:115:0x0271, B:116:0x0283, B:118:0x0287, B:120:0x028d, B:122:0x0293, B:11:0x0022, B:64:0x0102, B:66:0x010a, B:68:0x010e, B:69:0x0110, B:71:0x0118, B:74:0x011f, B:75:0x0130, B:77:0x0143, B:81:0x0153, B:83:0x0159, B:84:0x015d, B:88:0x016e, B:90:0x0179, B:92:0x01c7, B:89:0x0177, B:123:0x029f, B:124:0x02a3, B:126:0x02b7, B:128:0x02bb, B:130:0x02c1, B:132:0x02c7, B:133:0x02d1, B:16:0x0047, B:17:0x004a, B:19:0x0058, B:34:0x007a, B:36:0x0080, B:38:0x008c, B:41:0x0092, B:45:0x009c, B:51:0x00b1, B:52:0x00b7, B:54:0x00bf, B:46:0x00a1, B:48:0x00a9, B:55:0x00c5, B:58:0x00cb, B:60:0x00ec, B:23:0x0061, B:25:0x0069, B:27:0x006d, B:13:0x002a), top: B:154:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:71:0x0118 A[Catch: Exception -> 0x02d4, TryCatch #0 {Exception -> 0x02d4, blocks: (B:95:0x01e0, B:96:0x01e3, B:98:0x01e7, B:100:0x01ef, B:101:0x01f7, B:103:0x01fd, B:104:0x0214, B:105:0x0218, B:107:0x0233, B:109:0x0239, B:110:0x0253, B:111:0x0257, B:113:0x026b, B:115:0x0271, B:116:0x0283, B:118:0x0287, B:120:0x028d, B:122:0x0293, B:11:0x0022, B:64:0x0102, B:66:0x010a, B:68:0x010e, B:69:0x0110, B:71:0x0118, B:74:0x011f, B:75:0x0130, B:77:0x0143, B:81:0x0153, B:83:0x0159, B:84:0x015d, B:88:0x016e, B:90:0x0179, B:92:0x01c7, B:89:0x0177, B:123:0x029f, B:124:0x02a3, B:126:0x02b7, B:128:0x02bb, B:130:0x02c1, B:132:0x02c7, B:133:0x02d1, B:16:0x0047, B:17:0x004a, B:19:0x0058, B:34:0x007a, B:36:0x0080, B:38:0x008c, B:41:0x0092, B:45:0x009c, B:51:0x00b1, B:52:0x00b7, B:54:0x00bf, B:46:0x00a1, B:48:0x00a9, B:55:0x00c5, B:58:0x00cb, B:60:0x00ec, B:23:0x0061, B:25:0x0069, B:27:0x006d, B:13:0x002a), top: B:154:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x011f A[Catch: Exception -> 0x02d4, TryCatch #0 {Exception -> 0x02d4, blocks: (B:95:0x01e0, B:96:0x01e3, B:98:0x01e7, B:100:0x01ef, B:101:0x01f7, B:103:0x01fd, B:104:0x0214, B:105:0x0218, B:107:0x0233, B:109:0x0239, B:110:0x0253, B:111:0x0257, B:113:0x026b, B:115:0x0271, B:116:0x0283, B:118:0x0287, B:120:0x028d, B:122:0x0293, B:11:0x0022, B:64:0x0102, B:66:0x010a, B:68:0x010e, B:69:0x0110, B:71:0x0118, B:74:0x011f, B:75:0x0130, B:77:0x0143, B:81:0x0153, B:83:0x0159, B:84:0x015d, B:88:0x016e, B:90:0x0179, B:92:0x01c7, B:89:0x0177, B:123:0x029f, B:124:0x02a3, B:126:0x02b7, B:128:0x02bb, B:130:0x02c1, B:132:0x02c7, B:133:0x02d1, B:16:0x0047, B:17:0x004a, B:19:0x0058, B:34:0x007a, B:36:0x0080, B:38:0x008c, B:41:0x0092, B:45:0x009c, B:51:0x00b1, B:52:0x00b7, B:54:0x00bf, B:46:0x00a1, B:48:0x00a9, B:55:0x00c5, B:58:0x00cb, B:60:0x00ec, B:23:0x0061, B:25:0x0069, B:27:0x006d, B:13:0x002a), top: B:154:0x000d }] */
    public final Object invokeSuspend(Object obj) {
        Object value;
        C5084Mgi c5084Mgi;
        C5081Mge c5081Mge;
        Bitmap bitmap;
        String str;
        EditCanvasMediaParams editCanvasMediaParams;
        int iIntValue;
        int iIntValue2;
        Bitmap bitmap2;
        Yoq yoq;
        Object value2;
        boolean z;
        C5081Mge c5081Mge2;
        Object value3;
        C5344Mmo c5344Mmo;
        C5140Mhf c5140MhfA02;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Yoq yoq2;
        Object value4;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        Yoq yoq3;
        Object value5;
        C5318MmN c5318MmN;
        boolean z2;
        C5081Mge c5081Mge3;
        Object value6;
        Object objA05 = obj;
        1HI r7 = 1HI.A02;
        int i = this.label;
        int i2 = 1;
        try {
            if (i != 0) {
                if (i == 1) {
                    04M.A01(objA05);
                } else if (i == 2) {
                    i2 = this.I$0;
                    bitmap2 = (Bitmap) this.L$1;
                    04M.A01(objA05);
                    bitmap = bitmap2;
                    c5140MhfA02 = this.$repo.A02();
                    if (c5140MhfA02 != null || (imagineGeneratedMedia2 = c5140MhfA02.A02) == null) {
                        str = null;
                    } else {
                        str = imagineGeneratedMedia2.A08;
                    }
                    C5140Mhf c5140MhfA03 = this.$repo.A02();
                    imagineGeneratedMedia = c5140MhfA03 != null ? c5140MhfA03.A02 : null;
                    if (imagineGeneratedMedia != null) {
                        this.this$0.A0A.A02(C6613NOk.A04(imagineGeneratedMedia, 157));
                        yoq2 = this.this$0.A0K;
                        do {
                            value4 = yoq2.getValue();
                        } while (!yoq2.AYl(value4, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value4, null, null, null, imagineGeneratedMedia.A08, null, null, null, null, null, null, null, null, 0, 0, -3, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                    }
                    iIntValue = bitmap.getWidth();
                    iIntValue2 = bitmap.getHeight();
                    if (str != null || str.length() == 0) {
                        yoq = this.this$0.A0K;
                        do {
                            value2 = yoq.getValue();
                        } while (!yoq.AYl(value2, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value2, null, null, null, null, null, null, null, null, null, null, QJa.A00, null, 0, 0, -117440513, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                        z = this.$silent;
                        if (z) {
                            this.this$0.A0L = false;
                        }
                        if (!z && (c5081Mge2 = this.this$0.A08) != null) {
                            c5081Mge2.A01(new C5108Mh8("Could not prepare image for face detection", null));
                        }
                        return Unit.INSTANCE;
                    }
                    Yoq yoq4 = this.this$0.A0K;
                    do {
                        value3 = yoq4.getValue();
                        c5344Mmo = (C5344Mmo) value3;
                    } while (!yoq4.AYl(value3, C5344Mmo.A00(null, null, null, null, null, null, c5344Mmo, (c5344Mmo.A06 != MC5.FACE_SWAP || iIntValue <= 0 || iIntValue2 <= 0) ? c5344Mmo.A08 : new Float(iIntValue / iIntValue2), null, null, null, null, null, null, str, null, null, null, null, iIntValue, iIntValue2, 536346623, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                    InterfaceC6711NSf interfaceC6711NSf = this.$det;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.I$0 = i2;
                    this.I$1 = iIntValue;
                    this.I$2 = iIntValue2;
                    this.label = 3;
                    objA05 = interfaceC6711NSf.AhE(str, this, iIntValue, iIntValue2);
                    if (objA05 == r7) {
                        return r7;
                    }
                } else {
                    if (i != 3) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA05);
                }
                iN6 in6 = (iN6) objA05;
                if (in6 != null) {
                    List<C4421MOw> list = in6.A02;
                    if (list.isEmpty()) {
                        yoq3 = this.this$0.A0K;
                        do {
                            value5 = yoq3.getValue();
                        } while (!yoq3.AYl(value5, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value5, null, null, null, null, null, null, null, null, null, null, QJa.A00, null, 0, 0, -117440513, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                        c5318MmN = this.this$0.A05;
                        if (c5318MmN != null) {
                            C5318MmN.A00(c5318MmN).put("face_count", "0");
                            C5318MmN.A04(c5318MmN, "face_detection_no_faces");
                        }
                        z2 = this.$silent;
                        if (z2) {
                            this.this$0.A0L = false;
                        }
                        if (!z2 && (c5081Mge3 = this.this$0.A08) != null) {
                            c5081Mge3.A01(new C5108Mh8("No faces detected", null));
                        }
                    } else {
                        ArrayList arrayListA02 = 39B.A02(list);
                        for (C4421MOw c4421MOw : list) {
                            arrayListA02.add(new RectF(c4421MOw.A01, c4421MOw.A03, c4421MOw.A02, c4421MOw.A00));
                        }
                        Yoq yoq5 = this.this$0.A0K;
                        do {
                            value6 = yoq5.getValue();
                        } while (!yoq5.AYl(value6, C5344Mmo.A00((RectF) QJb.A0y(arrayListA02), null, null, null, null, null, (C5344Mmo) value6, null, null, null, null, null, null, null, null, null, null, arrayListA02, null, 0, 0, -117440513, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                        C5318MmN c5318MmN2 = this.this$0.A05;
                        if (c5318MmN2 != null) {
                            C5318MmN.A00(c5318MmN2).put("face_count", String.valueOf(arrayListA02.size()));
                            C5318MmN.A04(c5318MmN2, "face_detection_success");
                        }
                    }
                } else {
                    yoq3 = this.this$0.A0K;
                    do {
                        value5 = yoq3.getValue();
                    } while (!yoq3.AYl(value5, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value5, null, null, null, null, null, null, null, null, null, null, QJa.A00, null, 0, 0, -117440513, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                    c5318MmN = this.this$0.A05;
                    if (c5318MmN != null) {
                        C5318MmN.A00(c5318MmN).put("face_count", "0");
                        C5318MmN.A04(c5318MmN, "face_detection_no_faces");
                    }
                    z2 = this.$silent;
                    if (z2) {
                        this.this$0.A0L = false;
                    }
                    if (!z2) {
                        c5081Mge3.A01(new C5108Mh8("No faces detected", null));
                    }
                }
                return Unit.INSTANCE;
            }
            04M.A01(objA05);
            String str2 = AbstractC1600L6t.A0n(this.this$0.A0K).A0B;
            Application application = this.this$0.A00;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.L$0 = null;
            this.label = 1;
            objA05 = AbstractC5322MmR.A05(application, str2, this, jElapsedRealtime);
            if (objA05 == r7) {
                return r7;
            }
            bitmap = (Bitmap) objA05;
            str = AbstractC1600L6t.A0n(this.this$0.A0K).A0A;
            if (str == null) {
                editCanvasMediaParams = this.this$0.A07;
                str = editCanvasMediaParams.A0B;
                if (str == null) {
                    str = editCanvasMediaParams.A06;
                    if (str != null) {
                        str = null;
                    } else if (str.length() == 0) {
                        str = null;
                    }
                }
            } else {
                if (str.length() == 0) {
                    str = null;
                }
                if (str == null) {
                    editCanvasMediaParams = this.this$0.A07;
                    str = editCanvasMediaParams.A0B;
                    if (str == null) {
                        str = editCanvasMediaParams.A06;
                        if (str != null) {
                            str = null;
                        } else if (str.length() == 0) {
                            str = null;
                        }
                    }
                }
            }
            if (str == null) {
                i2 = 0;
                break;
            }
            for (int i3 = 0; i3 < str.length(); i3++) {
                if (!Character.isDigit(str.charAt(i3))) {
                    i2 = 0;
                    break;
                }
            }
            if (str != null && str.length() != 0 && i2 != 0) {
                if (bitmap != null) {
                    iIntValue = bitmap.getWidth();
                } else {
                    Integer num = this.this$0.A07.A04;
                    iIntValue = num != null ? num.intValue() : 0;
                }
                if (bitmap != null) {
                    iIntValue2 = bitmap.getHeight();
                } else {
                    Integer num2 = this.this$0.A07.A02;
                    iIntValue2 = num2 != null ? num2.intValue() : 0;
                }
            } else if (this.$repo == null || bitmap == null) {
                str = null;
                iIntValue = 0;
                iIntValue2 = 0;
            } else {
                this.this$0.A0D.invoke();
                C5084Mgi c5084Mgi2 = this.this$0;
                c5084Mgi2.A0I = 1G9.A04(1GE.A00, NIA.A01(bitmap, this.$repo, null, 84), c5084Mgi2.A0G);
                5Jf r0 = this.this$0.A0I;
                if (r0 != null) {
                    this.L$0 = null;
                    this.L$1 = bitmap;
                    this.L$2 = null;
                    this.I$0 = i2;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.label = 2;
                    if (r0.E80(this) == r7) {
                        return r7;
                    }
                    bitmap2 = bitmap;
                    bitmap = bitmap2;
                }
                c5140MhfA02 = this.$repo.A02();
                if (c5140MhfA02 != null) {
                    str = null;
                } else {
                    str = null;
                }
                C5140Mhf c5140MhfA04 = this.$repo.A02();
                if (c5140MhfA04 != null) {
                }
                if (imagineGeneratedMedia != null) {
                    this.this$0.A0A.A02(C6613NOk.A04(imagineGeneratedMedia, 157));
                    yoq2 = this.this$0.A0K;
                    do {
                        value4 = yoq2.getValue();
                    } while (!yoq2.AYl(value4, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value4, null, null, null, imagineGeneratedMedia.A08, null, null, null, null, null, null, null, null, 0, 0, -3, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                }
                iIntValue = bitmap.getWidth();
                iIntValue2 = bitmap.getHeight();
            }
            if (str != null) {
            }
            yoq = this.this$0.A0K;
            do {
                value2 = yoq.getValue();
            } while (!yoq.AYl(value2, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value2, null, null, null, null, null, null, null, null, null, null, QJa.A00, null, 0, 0, -117440513, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
            z = this.$silent;
            if (z) {
                this.this$0.A0L = false;
            }
            if (!z) {
                c5081Mge2.A01(new C5108Mh8("Could not prepare image for face detection", null));
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            Yoq yoq6 = this.this$0.A0K;
            do {
                value = yoq6.getValue();
            } while (!yoq6.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, QJa.A00, null, 0, 0, -117440513, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
            C5318MmN c5318MmN3 = this.this$0.A05;
            if (c5318MmN3 != null) {
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                C5318MmN.A00(c5318MmN3).put("error_message", message);
                C5318MmN.A04(c5318MmN3, "face_detection_failure");
            }
            boolean z3 = this.$silent;
            if (z3) {
                this.this$0.A0L = false;
            }
            if (!z3 && (c5081Mge = (c5084Mgi = this.this$0).A08) != null) {
                c5081Mge.A01(new C5108Mh8("Face detection failed", C6558NMg.A02(c5084Mgi, 127)));
            }
        }
    }
}
