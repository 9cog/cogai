.class public final Lmp;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final b:Lvr;


# instance fields
.field public a:I

.field public c:Lamq;

.field public d:Lamq;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lvr;

    .line 2
    .line 3
    const/16 v1, 0x14

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lvr;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lmp;->b:Lvr;

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public static a()Lmp;
    .locals 1

    .line 1
    sget-object v0, Lmp;->b:Lvr;

    .line 2
    .line 3
    invoke-virtual {v0}, Lvr;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lmp;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lmp;

    .line 12
    .line 13
    invoke-direct {v0}, Lmp;-><init>()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-object v0
    .line 17
    .line 18
.end method

.method public static b(Lmp;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lmp;->a:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lmp;->c:Lamq;

    .line 6
    .line 7
    iput-object v0, p0, Lmp;->d:Lamq;

    .line 8
    .line 9
    sget-object v0, Lmp;->b:Lvr;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lvr;->b(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
