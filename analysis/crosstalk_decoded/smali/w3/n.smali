.class public final Lw3/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/concurrent/Executor;

.field static final b:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lw3/k0;

    invoke-direct {v0}, Lw3/k0;-><init>()V

    sput-object v0, Lw3/n;->a:Ljava/util/concurrent/Executor;

    new-instance v0, Lw3/j0;

    invoke-direct {v0}, Lw3/j0;-><init>()V

    sput-object v0, Lw3/n;->b:Ljava/util/concurrent/Executor;

    return-void
.end method
