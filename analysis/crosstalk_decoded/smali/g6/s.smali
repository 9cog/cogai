.class public final Lg6/s;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field private static final zza:Lg6/s;


# instance fields
.field private zzd:I

.field private zze:I

.field private zzf:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

.field private zzg:Ljava/lang/String;

.field private zzh:I

.field private zzi:Lg6/h0;

.field private zzj:Lg6/o0;

.field private zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l1;

.field private zzl:Lg6/i;

.field private zzm:Lg6/q;

.field private zzn:Lg6/l;

.field private zzo:Lg6/e;

.field private zzp:Lg6/f0;

.field private zzq:Lg6/j0;

.field private zzr:Lg6/b0;

.field private zzs:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

.field private zzt:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n3;

.field private zzu:Ljava/lang/String;

.field private zzv:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

.field private zzw:Z

.field private zzx:D

.field private zzy:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

.field private zzz:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lg6/s;

    invoke-direct {v0}, Lg6/s;-><init>()V

    sput-object v0, Lg6/s;->zza:Lg6/s;

    const-class v1, Lg6/s;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lg6/s;->zzz:B

    sget-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    iput-object v0, p0, Lg6/s;->zzf:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    const-string v1, ""

    iput-object v1, p0, Lg6/s;->zzg:Ljava/lang/String;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v2

    iput-object v2, p0, Lg6/s;->zzs:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->u()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n3;

    move-result-object v2

    iput-object v2, p0, Lg6/s;->zzt:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n3;

    iput-object v1, p0, Lg6/s;->zzu:Ljava/lang/String;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v1

    iput-object v1, p0, Lg6/s;->zzv:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lg6/s;->zzw:Z

    iput-object v0, p0, Lg6/s;->zzy:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    return-void
.end method

.method static synthetic L()Lg6/s;
    .locals 1

    sget-object v0, Lg6/s;->zza:Lg6/s;

    return-object v0
.end method

.method static synthetic X(Lg6/s;ILg6/g;)V
    .locals 2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lg6/s;->zzs:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;->a()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->w(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v0

    iput-object v0, p0, Lg6/s;->zzs:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    :cond_0
    iget-object p0, p0, Lg6/s;->zzs:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-interface {p0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method protected final H(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    const-class p3, Lg6/g;

    add-int/lit8 p1, p1, -0x1

    if-eqz p1, :cond_5

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x5

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    if-eq p1, v5, :cond_4

    if-eq p1, v4, :cond_3

    const/4 p3, 0x0

    if-eq p1, v3, :cond_2

    if-eq p1, v2, :cond_1

    if-nez p2, :cond_0

    const/4 v0, 0x0

    :cond_0
    iput-byte v0, p0, Lg6/s;->zzz:B

    return-object p3

    :cond_1
    sget-object p1, Lg6/s;->zza:Lg6/s;

    return-object p1

    :cond_2
    new-instance p1, Lg6/r;

    invoke-direct {p1, p3}, Lg6/r;-><init>(Lg6/b;)V

    return-object p1

    :cond_3
    new-instance p1, Lg6/s;

    invoke-direct {p1}, Lg6/s;-><init>()V

    return-object p1

    :cond_4
    const/16 p1, 0x1a

    new-array p1, p1, [Ljava/lang/Object;

    const-string p2, "zzd"

    aput-object p2, p1, v1

    const-string p2, "zze"

    aput-object p2, p1, v0

    sget-object p2, Lg6/u;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l3;

    aput-object p2, p1, v5

    const-string p2, "zzf"

    aput-object p2, p1, v4

    const-string p2, "zzg"

    aput-object p2, p1, v3

    const-string p2, "zzh"

    aput-object p2, p1, v2

    const/4 p2, 0x6

    sget-object v0, Lg6/x;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l3;

    aput-object v0, p1, p2

    const/4 p2, 0x7

    const-string v0, "zzi"

    aput-object v0, p1, p2

    const/16 p2, 0x8

    const-string v0, "zzj"

    aput-object v0, p1, p2

    const/16 p2, 0x9

    const-string v0, "zzk"

    aput-object v0, p1, p2

    const/16 p2, 0xa

    const-string v0, "zzl"

    aput-object v0, p1, p2

    const/16 p2, 0xb

    const-string v0, "zzm"

    aput-object v0, p1, p2

    const/16 p2, 0xc

    const-string v0, "zzn"

    aput-object v0, p1, p2

    const/16 p2, 0xd

    const-string v0, "zzs"

    aput-object v0, p1, p2

    const/16 p2, 0xe

    aput-object p3, p1, p2

    const/16 p2, 0xf

    const-string v0, "zzu"

    aput-object v0, p1, p2

    const/16 p2, 0x10

    const-string v0, "zzv"

    aput-object v0, p1, p2

    const/16 p2, 0x11

    aput-object p3, p1, p2

    const/16 p2, 0x12

    const-string p3, "zzy"

    aput-object p3, p1, p2

    const/16 p2, 0x13

    const-string p3, "zzo"

    aput-object p3, p1, p2

    const/16 p2, 0x14

    const-string p3, "zzp"

    aput-object p3, p1, p2

    const/16 p2, 0x15

    const-string p3, "zzq"

    aput-object p3, p1, p2

    const/16 p2, 0x16

    const-string p3, "zzt"

    aput-object p3, p1, p2

    const/16 p2, 0x17

    const-string p3, "zzr"

    aput-object p3, p1, p2

    const/16 p2, 0x18

    const-string p3, "zzw"

    aput-object p3, p1, p2

    const/16 p2, 0x19

    const-string p3, "zzx"

    aput-object p3, p1, p2

    sget-object p2, Lg6/s;->zza:Lg6/s;

    const-string p3, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0003\u000b\u0001\u1d0c\u0000\u0002\u150a\u0001\u0003\u1508\u0002\u0004\u1d0c\u0003\u0005\u1409\u0004\u0006\u1009\u0005\u0007\u1009\u0006\u0008\u1409\u0007\t\u1409\u0008\n\u1409\t\u000b\u041b\u000c\u1008\u000e\r\u041b\u000e\u100a\u0011\u000f\u1409\n\u0010\u1009\u000b\u0011\u1009\u000c\u0012\u0016\u0013\u1009\r\u0014\u1007\u000f\u0015\u1000\u0010"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_5
    iget-byte p1, p0, Lg6/s;->zzz:B

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final I()I
    .locals 1

    iget v0, p0, Lg6/s;->zzh:I

    invoke-static {v0}, Lg6/y;->a(I)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    :cond_0
    return v0
.end method

.method public final J()I
    .locals 1

    iget-object v0, p0, Lg6/s;->zzs:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public final K()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l1;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l1;

    if-nez v0, :cond_0

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l1;->J()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l1;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final M()Lg6/f0;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzp:Lg6/f0;

    if-nez v0, :cond_0

    invoke-static {}, Lg6/f0;->L()Lg6/f0;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final N()Lg6/h0;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzi:Lg6/h0;

    if-nez v0, :cond_0

    invoke-static {}, Lg6/h0;->K()Lg6/h0;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final O()Lg6/j0;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzq:Lg6/j0;

    if-nez v0, :cond_0

    invoke-static {}, Lg6/j0;->J()Lg6/j0;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final P()Lg6/o0;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzj:Lg6/o0;

    if-nez v0, :cond_0

    invoke-static {}, Lg6/o0;->J()Lg6/o0;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final Q()Lg6/e;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzo:Lg6/e;

    if-nez v0, :cond_0

    invoke-static {}, Lg6/e;->L()Lg6/e;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final R()Lg6/i;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzl:Lg6/i;

    if-nez v0, :cond_0

    invoke-static {}, Lg6/i;->J()Lg6/i;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final S()Lg6/l;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzn:Lg6/l;

    if-nez v0, :cond_0

    invoke-static {}, Lg6/l;->J()Lg6/l;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final T()Lg6/q;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzm:Lg6/q;

    if-nez v0, :cond_0

    invoke-static {}, Lg6/q;->J()Lg6/q;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final U()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzf:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    return-object v0
.end method

.method public final V()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzg:Ljava/lang/String;

    return-object v0
.end method

.method public final W()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lg6/s;->zzs:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    return-object v0
.end method

.method public final Y()Z
    .locals 1

    iget v0, p0, Lg6/s;->zzd:I

    and-int/lit16 v0, v0, 0x800

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final Z()Z
    .locals 1

    iget v0, p0, Lg6/s;->zzd:I

    and-int/lit8 v0, v0, 0x10

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final a0()Z
    .locals 1

    iget v0, p0, Lg6/s;->zzd:I

    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b0()Z
    .locals 1

    iget v0, p0, Lg6/s;->zzd:I

    and-int/lit8 v0, v0, 0x20

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final c0()Z
    .locals 1

    iget v0, p0, Lg6/s;->zzd:I

    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final d0()Z
    .locals 1

    iget v0, p0, Lg6/s;->zzd:I

    and-int/lit8 v0, v0, 0x40

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final e0()Z
    .locals 1

    iget v0, p0, Lg6/s;->zzd:I

    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final f0()Z
    .locals 1

    iget v0, p0, Lg6/s;->zzd:I

    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final g0()Z
    .locals 1

    iget v0, p0, Lg6/s;->zzd:I

    and-int/lit16 v0, v0, 0x100

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final h0()I
    .locals 1

    iget v0, p0, Lg6/s;->zze:I

    invoke-static {v0}, Lg6/v;->a(I)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    :cond_0
    return v0
.end method
