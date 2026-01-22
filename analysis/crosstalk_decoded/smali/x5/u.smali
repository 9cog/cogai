.class final enum Lx5/u;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# static fields
.field public static final enum zza:Lx5/u;

.field private static final synthetic zzb:[Lx5/u;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lx5/u;

    const-string v1, "INSTANCE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lx5/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx5/u;->zza:Lx5/u;

    const/4 v1, 0x1

    new-array v1, v1, [Lx5/u;

    aput-object v0, v1, v2

    sput-object v1, Lx5/u;->zzb:[Lx5/u;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    const-string p1, "INSTANCE"

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static values()[Lx5/u;
    .locals 1

    sget-object v0, Lx5/u;->zzb:[Lx5/u;

    invoke-virtual {v0}, [Lx5/u;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lx5/u;

    return-object v0
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    invoke-static {}, Lx5/g;->a()Lx5/g;

    move-result-object v0

    invoke-static {v0}, Lx5/g;->e(Lx5/g;)Landroid/os/Handler;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
