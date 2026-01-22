.class public final Lcom/google/android/gms/internal/play_billing/b6;
.super Lcom/google/android/gms/internal/play_billing/g2;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/n3;


# static fields
.field private static final zzb:Lcom/google/android/gms/internal/play_billing/m2;

.field private static final zzd:Lcom/google/android/gms/internal/play_billing/b6;


# instance fields
.field private zze:I

.field private zzf:Ljava/lang/String;

.field private zzg:I

.field private zzh:Lcom/google/android/gms/internal/play_billing/l2;

.field private zzi:Lcom/google/android/gms/internal/play_billing/n2;

.field private zzj:Lcom/google/android/gms/internal/play_billing/u5;

.field private zzk:Z

.field private zzl:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/google/android/gms/internal/play_billing/v5;

    invoke-direct {v0}, Lcom/google/android/gms/internal/play_billing/v5;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/play_billing/b6;->zzb:Lcom/google/android/gms/internal/play_billing/m2;

    new-instance v0, Lcom/google/android/gms/internal/play_billing/b6;

    invoke-direct {v0}, Lcom/google/android/gms/internal/play_billing/b6;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/play_billing/b6;->zzd:Lcom/google/android/gms/internal/play_billing/b6;

    const-class v1, Lcom/google/android/gms/internal/play_billing/b6;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/g2;->v(Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/g2;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/g2;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzf:Ljava/lang/String;

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/g2;->o()Lcom/google/android/gms/internal/play_billing/l2;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzh:Lcom/google/android/gms/internal/play_billing/l2;

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/g2;->p()Lcom/google/android/gms/internal/play_billing/n2;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzi:Lcom/google/android/gms/internal/play_billing/n2;

    return-void
.end method

.method static synthetic B()Lcom/google/android/gms/internal/play_billing/b6;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/play_billing/b6;->zzd:Lcom/google/android/gms/internal/play_billing/b6;

    return-object v0
.end method

.method public static C([BLcom/google/android/gms/internal/play_billing/s1;)Lcom/google/android/gms/internal/play_billing/b6;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/play_billing/b6;->zzd:Lcom/google/android/gms/internal/play_billing/b6;

    invoke-static {v0, p0, p1}, Lcom/google/android/gms/internal/play_billing/g2;->n(Lcom/google/android/gms/internal/play_billing/g2;[BLcom/google/android/gms/internal/play_billing/s1;)Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object p0

    check-cast p0, Lcom/google/android/gms/internal/play_billing/b6;

    return-object p0
.end method

.method static synthetic D(Lcom/google/android/gms/internal/play_billing/b6;Lcom/google/android/gms/internal/play_billing/s6;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzi:Lcom/google/android/gms/internal/play_billing/n2;

    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/n2;->a()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/g2;->q(Lcom/google/android/gms/internal/play_billing/n2;)Lcom/google/android/gms/internal/play_billing/n2;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzi:Lcom/google/android/gms/internal/play_billing/n2;

    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzi:Lcom/google/android/gms/internal/play_billing/n2;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method static synthetic E(Lcom/google/android/gms/internal/play_billing/b6;Lcom/google/android/gms/internal/play_billing/u5;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzj:Lcom/google/android/gms/internal/play_billing/u5;

    iget p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zze:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zze:I

    return-void
.end method

.method static synthetic F(Lcom/google/android/gms/internal/play_billing/b6;Z)V
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zze:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zze:I

    iput-boolean p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzk:Z

    return-void
.end method

.method static synthetic G(Lcom/google/android/gms/internal/play_billing/b6;Z)V
    .locals 0

    iget p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zze:I

    or-int/lit8 p1, p1, 0x10

    iput p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zze:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzl:Z

    return-void
.end method

.method static synthetic H(Lcom/google/android/gms/internal/play_billing/b6;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzh:Lcom/google/android/gms/internal/play_billing/l2;

    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/n2;->a()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_0

    const/16 v1, 0xa

    goto :goto_0

    :cond_0
    add-int/2addr v1, v1

    :goto_0
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/play_billing/l2;->q(I)Lcom/google/android/gms/internal/play_billing/l2;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzh:Lcom/google/android/gms/internal/play_billing/l2;

    :cond_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/y5;

    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzh:Lcom/google/android/gms/internal/play_billing/l2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/y5;->zza()I

    move-result v0

    invoke-interface {v1, v0}, Lcom/google/android/gms/internal/play_billing/l2;->d(I)V

    goto :goto_1

    :cond_2
    return-void
.end method

.method static synthetic I(Lcom/google/android/gms/internal/play_billing/b6;I)V
    .locals 0

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zzg:I

    iget p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zze:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/google/android/gms/internal/play_billing/b6;->zze:I

    return-void
.end method

.method public static J()Lcom/google/android/gms/internal/play_billing/z5;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/play_billing/b6;->zzd:Lcom/google/android/gms/internal/play_billing/b6;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/g2;->k()Lcom/google/android/gms/internal/play_billing/c2;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/z5;

    return-object v0
.end method


# virtual methods
.method protected final z(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x5

    const/4 v0, 0x4

    const/4 v1, 0x3

    const/4 v2, 0x2

    if-eq p1, v2, :cond_3

    if-eq p1, v1, :cond_2

    const/4 p2, 0x0

    if-eq p1, v0, :cond_1

    if-eq p1, p3, :cond_0

    return-object p2

    :cond_0
    sget-object p1, Lcom/google/android/gms/internal/play_billing/b6;->zzd:Lcom/google/android/gms/internal/play_billing/b6;

    return-object p1

    :cond_1
    new-instance p1, Lcom/google/android/gms/internal/play_billing/z5;

    invoke-direct {p1, p2}, Lcom/google/android/gms/internal/play_billing/z5;-><init>(Lcom/google/android/gms/internal/play_billing/v5;)V

    return-object p1

    :cond_2
    new-instance p1, Lcom/google/android/gms/internal/play_billing/b6;

    invoke-direct {p1}, Lcom/google/android/gms/internal/play_billing/b6;-><init>()V

    return-object p1

    :cond_3
    const/16 p1, 0xb

    new-array p1, p1, [Ljava/lang/Object;

    const/4 v3, 0x0

    const-string v4, "zze"

    aput-object v4, p1, v3

    const-string v3, "zzf"

    aput-object v3, p1, p2

    const-string p2, "zzg"

    aput-object p2, p1, v2

    sget-object p2, Lcom/google/android/gms/internal/play_billing/a6;->a:Lcom/google/android/gms/internal/play_billing/k2;

    aput-object p2, p1, v1

    const-string p2, "zzh"

    aput-object p2, p1, v0

    sget-object p2, Lcom/google/android/gms/internal/play_billing/x5;->a:Lcom/google/android/gms/internal/play_billing/k2;

    aput-object p2, p1, p3

    const/4 p2, 0x6

    const-string p3, "zzi"

    aput-object p3, p1, p2

    const/4 p2, 0x7

    const-class p3, Lcom/google/android/gms/internal/play_billing/s6;

    aput-object p3, p1, p2

    const/16 p2, 0x8

    const-string p3, "zzj"

    aput-object p3, p1, p2

    const/16 p2, 0x9

    const-string p3, "zzk"

    aput-object p3, p1, p2

    const/16 p2, 0xa

    const-string p3, "zzl"

    aput-object p3, p1, p2

    sget-object p2, Lcom/google/android/gms/internal/play_billing/b6;->zzd:Lcom/google/android/gms/internal/play_billing/b6;

    const-string p3, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001\u1008\u0000\u0002\u180c\u0001\u0003\u082c\u0004\u001b\u0005\u1009\u0002\u0006\u1007\u0003\u0007\u1007\u0004"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/g2;->s(Lcom/google/android/gms/internal/play_billing/m3;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
