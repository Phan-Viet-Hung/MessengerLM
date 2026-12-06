package X;

import app.hushmessenger.extension.TonePalette;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5191Mib {
    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    public static final ImagineVideoGeneration A00(InterfaceC6960Nap interfaceC6960Nap, String str, String str2) {
        Integer num;
        String id = interfaceC6960Nap.getId();
        if (id == null) {
            return null;
        }
        MF2 mf2D7V = interfaceC6960Nap.D7V();
        if (mf2D7V != null) {
            switch (mf2D7V.ordinal()) {
                case TonePalette.NEUTRAL /* 1 */:
                    num = 0Rv.A0j;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                case 6:
                case 8:
                default:
                    num = 0Rv.A15;
                    break;
                case 3:
                    num = 0Rv.A00;
                    break;
                case 4:
                    num = 0Rv.A01;
                    break;
                case 5:
                    num = 0Rv.A0C;
                    break;
                case 7:
                    num = 0Rv.A0N;
                    break;
                case 9:
                    num = 0Rv.A0u;
                    break;
                case 10:
                    num = 0Rv.A0Y;
                    break;
            }
        } else {
            num = 0Rv.A15;
        }
        String strBoJ = interfaceC6960Nap.BoJ();
        String strDQZ = interfaceC6960Nap.DQZ();
        if (strDQZ == null) {
            strDQZ = "";
        }
        return new ImagineVideoGeneration(null, num, id, str, str2, strBoJ, strDQZ, null, interfaceC6960Nap.Bdw(), interfaceC6960Nap.getCreationTime());
    }

    public static final ImagineVideoGeneration A01(InterfaceC6932NaN interfaceC6932NaN) {
        NXK nxkCl7;
        ImmutableList immutableListBZF;
        NXJ nxj;
        NXI nxiCQM;
        NXH nxhCJp;
        ImmutableList immutableListBZF2;
        NXG nxg;
        NZ8 nz8CQL;
        NXF nxfDRb;
        ImmutableList immutableListBZF3;
        NXE nxe;
        NXD nxdCQK;
        InterfaceC6960Nap interfaceC6960NapAG1;
        NXL nxlCl6 = interfaceC6932NaN.Cl6();
        if (nxlCl6 == null || (nxkCl7 = nxlCl6.Cl7()) == null || (immutableListBZF = nxkCl7.BZF()) == null || (nxj = (NXJ) QJb.A0y(immutableListBZF)) == null || (nxiCQM = nxj.CQM()) == null || (nxhCJp = nxiCQM.CJp()) == null || (immutableListBZF2 = nxhCJp.BZF()) == null || (nxg = (NXG) QJb.A0y(immutableListBZF2)) == null || (nz8CQL = nxg.CQL()) == null || (nxfDRb = nz8CQL.DRb()) == null || (immutableListBZF3 = nxfDRb.BZF()) == null || (nxe = (NXE) QJb.A0y(immutableListBZF3)) == null || (nxdCQK = nxe.CQK()) == null || (interfaceC6960NapAG1 = nxdCQK.AG1()) == null) {
            return null;
        }
        return A00(interfaceC6960NapAG1, interfaceC6932NaN.BNN(), nz8CQL.getId());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    public static final ImagineVideoPromptPiece A02(InterfaceC6949Nae interfaceC6949Nae, boolean z, boolean z2) {
        String strDP6;
        String strDP7;
        ImmutableList immutableListBZF;
        ImmutableList immutableListBZF2;
        Object next;
        InterfaceC6931NaM interfaceC6931NaMCQI;
        NXC nxcClX = interfaceC6949Nae.ClX();
        if (nxcClX == null || (immutableListBZF2 = nxcClX.BZF()) == null) {
            strDP6 = null;
        } else {
            Iterator it = immutableListBZF2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                NXB nxb = (NXB) next;
                InterfaceC6931NaM interfaceC6931NaMCQI2 = nxb.CQI();
                if ((interfaceC6931NaMCQI2 != null ? interfaceC6931NaMCQI2.Bwj() : null) == MGD.SQUARE) {
                    InterfaceC6931NaM interfaceC6931NaMCQI3 = nxb.CQI();
                    if ((interfaceC6931NaMCQI3 != null ? interfaceC6931NaMCQI3.B1Y() : null) == MGE.IMAGE) {
                        break;
                    }
                }
            }
            NXB nxb2 = (NXB) next;
            if (nxb2 == null || (interfaceC6931NaMCQI = nxb2.CQI()) == null) {
                strDP6 = null;
            } else {
                strDP6 = interfaceC6931NaMCQI.DP6();
            }
        }
        MGD mgd = MGD.LANDSCAPE;
        NXC nxcClX2 = interfaceC6949Nae.ClX();
        if (nxcClX2 == null || (immutableListBZF = nxcClX2.BZF()) == null) {
            strDP7 = null;
            break;
        }
        ArrayList arrayListA0z = 001.A0z();
        Iterator it2 = immutableListBZF.iterator();
        while (it2.hasNext()) {
            InterfaceC6931NaM interfaceC6931NaMCQI4 = ((NXB) it2.next()).CQI();
            if (interfaceC6931NaMCQI4 != null) {
                arrayListA0z.add(interfaceC6931NaMCQI4);
            }
        }
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj : arrayListA0z) {
            InterfaceC6931NaM interfaceC6931NaM = (InterfaceC6931NaM) obj;
            if (interfaceC6931NaM.B1Y() == MGE.VIDEO && !interfaceC6931NaM.E6M() && interfaceC6931NaM.Bwj() == mgd) {
                arrayListA0z2.add(obj);
            }
        }
        Iterator it3 = arrayListA0z2.iterator();
        do {
            if (!it3.hasNext()) {
                strDP7 = null;
                break;
            }
            strDP7 = ((InterfaceC6931NaM) it3.next()).DP6();
        } while (strDP7 == null);
        String id = interfaceC6949Nae.getId();
        if (id == null) {
            return null;
        }
        String strBXV = interfaceC6949Nae.BXV();
        if (strBXV == null) {
            strBXV = "";
        }
        String strC7h = interfaceC6949Nae.C7h();
        if (strC7h == null) {
            strC7h = "";
        }
        String strBVl = interfaceC6949Nae.BVl();
        if (strBVl == null) {
            strBVl = "";
        }
        ImagineVideoPromptPiece imagineVideoPromptPiece = new ImagineVideoPromptPiece();
        imagineVideoPromptPiece.A02 = id;
        imagineVideoPromptPiece.A01 = strBXV;
        imagineVideoPromptPiece.A04 = strC7h;
        imagineVideoPromptPiece.A00 = strBVl;
        imagineVideoPromptPiece.A03 = strDP6;
        imagineVideoPromptPiece.A05 = strDP7;
        imagineVideoPromptPiece.A07 = z;
        imagineVideoPromptPiece.A06 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return imagineVideoPromptPiece;
    }
}
