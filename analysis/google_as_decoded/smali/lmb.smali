.class final Llmb;
.super Llge;
.source "PG"


# static fields
.field static final a:Llmb;


# instance fields
.field final transient b:[Ljava/lang/Object;

.field private final transient c:Ljava/lang/Object;

.field private final transient d:I

.field private final transient e:I

.field private final transient f:Llmb;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Llmb;

    .line 2
    .line 3
    invoke-direct {v0}, Llmb;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Llmb;->a:Llmb;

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

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Llge;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Llmb;->c:Ljava/lang/Object;

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/Object;

    iput-object v1, p0, Llmb;->b:[Ljava/lang/Object;

    iput v0, p0, Llmb;->d:I

    iput v0, p0, Llmb;->e:I

    iput-object p0, p0, Llmb;->f:Llmb;

    return-void
.end method

.method private constructor <init>(Ljava/lang/Object;[Ljava/lang/Object;ILlmb;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Llge;-><init>()V

    iput-object p1, p0, Llmb;->c:Ljava/lang/Object;

    iput-object p2, p0, Llmb;->b:[Ljava/lang/Object;

    const/4 p1, 0x1

    iput p1, p0, Llmb;->d:I

    iput p3, p0, Llmb;->e:I

    iput-object p4, p0, Llmb;->f:Llmb;

    return-void
.end method

.method public constructor <init>([Ljava/lang/Object;I)V
    .locals 2

    .line 3
    invoke-direct {p0}, Llge;-><init>()V

    iput-object p1, p0, Llmb;->b:[Ljava/lang/Object;

    iput p2, p0, Llmb;->e:I

    const/4 v0, 0x0

    iput v0, p0, Llmb;->d:I

    const/4 v1, 0x2

    if-lt p2, v1, :cond_0

    invoke-static {p2}, Llhz;->C(I)I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    .line 4
    :goto_0
    invoke-static {p1, p2, v1, v0}, Llmh;->s([Ljava/lang/Object;III)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Llmb;->c:Ljava/lang/Object;

    const/4 v0, 0x1

    .line 5
    invoke-static {p1, p2, v1, v0}, Llmh;->s([Ljava/lang/Object;III)Ljava/lang/Object;

    move-result-object v0

    new-instance v1, Llmb;

    invoke-direct {v1, v0, p1, p2, p0}, Llmb;-><init>(Ljava/lang/Object;[Ljava/lang/Object;ILlmb;)V

    iput-object v1, p0, Llmb;->f:Llmb;

    return-void
.end method


# virtual methods
.method public final a()Llge;
    .locals 0

    .line 1
    iget-object p0, p0, Llmb;->f:Llmb;

    .line 2
    .line 3
    return-object p0
    .line 4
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

.method public final bw()Llhz;
    .locals 4

    .line 1
    iget-object v0, p0, Llmb;->b:[Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, Llmb;->d:I

    .line 4
    .line 5
    iget v2, p0, Llmb;->e:I

    .line 6
    .line 7
    new-instance v3, Llme;

    .line 8
    .line 9
    invoke-direct {v3, p0, v0, v1, v2}, Llme;-><init>(Llgy;[Ljava/lang/Object;II)V

    .line 10
    .line 11
    .line 12
    return-object v3
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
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

.method public final d()Llhz;
    .locals 4

    .line 1
    new-instance v0, Llmg;

    .line 2
    .line 3
    iget-object v1, p0, Llmb;->b:[Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, Llmb;->d:I

    .line 6
    .line 7
    iget v3, p0, Llmb;->e:I

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Llmg;-><init>([Ljava/lang/Object;II)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Llmf;

    .line 13
    .line 14
    invoke-direct {v1, p0, v0}, Llmf;-><init>(Llgy;Llgq;)V

    .line 15
    .line 16
    .line 17
    return-object v1
    .line 18
.end method

.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Llmb;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Llmb;->b:[Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, Llmb;->e:I

    .line 6
    .line 7
    iget p0, p0, Llmb;->d:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0, p1}, Llmh;->t(Ljava/lang/Object;[Ljava/lang/Object;IILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    :cond_0
    return-object p0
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

.method public final size()I
    .locals 0

    .line 1
    iget p0, p0, Llmb;->e:I

    .line 2
    .line 3
    return p0
    .line 4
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

.method public writeReplace()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-super {p0}, Llge;->writeReplace()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
