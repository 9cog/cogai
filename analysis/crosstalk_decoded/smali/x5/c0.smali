.class public final synthetic Lx5/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/g;


# static fields
.field public static final synthetic a:Lx5/c0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lx5/c0;

    invoke-direct {v0}, Lx5/c0;-><init>()V

    sput-object v0, Lx5/c0;->a:Lx5/c0;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Exception;)V
    .locals 2

    const-string v0, "OptionalModuleUtils"

    const-string v1, "Failed to check feature availability"

    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method
