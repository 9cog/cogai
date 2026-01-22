.class public final enum Lq3/cd;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lq3/p2;


# static fields
.field public static final enum zza:Lq3/cd;

.field public static final enum zzb:Lq3/cd;

.field public static final enum zzc:Lq3/cd;

.field public static final enum zzd:Lq3/cd;

.field private static final synthetic zze:[Lq3/cd;


# instance fields
.field private final zzf:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lq3/cd;

    const-string v1, "TYPE_UNKNOWN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lq3/cd;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lq3/cd;->zza:Lq3/cd;

    new-instance v1, Lq3/cd;

    const-string v3, "TYPE_THIN"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v4}, Lq3/cd;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lq3/cd;->zzb:Lq3/cd;

    new-instance v3, Lq3/cd;

    const-string v5, "TYPE_THICK"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v6}, Lq3/cd;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lq3/cd;->zzc:Lq3/cd;

    new-instance v5, Lq3/cd;

    const-string v7, "TYPE_GMV"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v8}, Lq3/cd;-><init>(Ljava/lang/String;II)V

    sput-object v5, Lq3/cd;->zzd:Lq3/cd;

    const/4 v7, 0x4

    new-array v7, v7, [Lq3/cd;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    sput-object v7, Lq3/cd;->zze:[Lq3/cd;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lq3/cd;->zzf:I

    return-void
.end method

.method public static values()[Lq3/cd;
    .locals 1

    sget-object v0, Lq3/cd;->zze:[Lq3/cd;

    invoke-virtual {v0}, [Lq3/cd;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lq3/cd;

    return-object v0
.end method


# virtual methods
.method public final zza()I
    .locals 1

    iget v0, p0, Lq3/cd;->zzf:I

    return v0
.end method
