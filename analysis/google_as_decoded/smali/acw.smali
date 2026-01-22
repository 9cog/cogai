.class public final Lacw;
.super Lace;
.source "PG"


# static fields
.field public static final a:Lacg;


# instance fields
.field public final b:Lqb;

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lacv;

    .line 2
    .line 3
    invoke-direct {v0}, Lacv;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lacw;->a:Lacg;

    .line 7
    .line 8
    return-void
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

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lace;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lqb;

    .line 5
    .line 6
    invoke-direct {v0}, Lqb;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lacw;->b:Lqb;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lacw;->c:Z

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lacw;->c:Z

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

.method public final b()Lact;
    .locals 1

    .line 1
    iget-object p0, p0, Lacw;->b:Lqb;

    .line 2
    .line 3
    const v0, 0xd431

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0}, Lqc;->a(Lqb;I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lact;

    .line 11
    .line 12
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method protected final c()V
    .locals 5

    .line 1
    iget-object v0, p0, Lacw;->b:Lqb;

    .line 2
    .line 3
    invoke-virtual {v0}, Lqb;->b()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_0

    .line 10
    .line 11
    iget-object v3, p0, Lacw;->b:Lqb;

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Lqb;->c(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lact;

    .line 18
    .line 19
    invoke-virtual {v3}, Lact;->k()V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p0, p0, Lacw;->b:Lqb;

    .line 26
    .line 27
    iget v0, p0, Lqb;->d:I

    .line 28
    .line 29
    iget-object v2, p0, Lqb;->c:[Ljava/lang/Object;

    .line 30
    .line 31
    move v3, v1

    .line 32
    :goto_1
    if-ge v3, v0, :cond_1

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    aput-object v4, v2, v3

    .line 36
    .line 37
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    iput v1, p0, Lqb;->d:I

    .line 41
    .line 42
    iput-boolean v1, p0, Lqb;->a:Z

    .line 43
    .line 44
    return-void
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
