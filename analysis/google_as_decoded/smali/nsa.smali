.class public final Lnsa;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lnoc;Lnih;)V
    .locals 0

    .line 2
    iput-object p2, p0, Lnsa;->a:Ljava/lang/Object;

    iput-object p1, p0, Lnsa;->b:Ljava/lang/Object;

    invoke-direct {p0}, Lnsa;-><init>()V

    return-void
.end method

.method public constructor <init>(Lpar;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 3
    iput-object p2, p0, Lnsa;->b:Ljava/lang/Object;

    iput-object p1, p0, Lnsa;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
