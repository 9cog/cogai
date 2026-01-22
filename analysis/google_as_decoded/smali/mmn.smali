.class final Lmmn;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:I

.field public b:J

.field public c:Ljava/lang/Object;

.field public final d:Lmnl;

.field public e:I


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lmnl;->a:Lmnl;

    .line 2
    sget-object v0, Lmpt;->a:Lmpt;

    sget-object v0, Lmnl;->a:Lmnl;

    iput-object v0, p0, Lmmn;->d:Lmnl;

    return-void
.end method

.method public constructor <init>(Lmnl;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lmmn;->d:Lmnl;

    return-void
.end method
