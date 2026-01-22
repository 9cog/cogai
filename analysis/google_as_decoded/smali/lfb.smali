.class final Llfb;
.super Llct;
.source "PG"


# instance fields
.field final synthetic a:Llfc;

.field private b:I

.field private final c:I


# direct methods
.method public constructor <init>(Llfc;)V
    .locals 1

    .line 1
    iput-object p1, p0, Llfb;->a:Llfc;

    .line 2
    .line 3
    invoke-direct {p0}, Llct;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, -0x1

    .line 7
    iput v0, p0, Llfb;->b:I

    .line 8
    .line 9
    invoke-virtual {p1}, Llfc;->a()Llgy;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Llmh;

    .line 14
    .line 15
    iget p1, p1, Llmh;->c:I

    .line 16
    .line 17
    iput p1, p0, Llfb;->c:I

    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method protected final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Llfb;->b:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Llfb;->b:I

    .line 6
    .line 7
    :goto_0
    iget v0, p0, Llfb;->b:I

    .line 8
    .line 9
    iget v1, p0, Llfb;->c:I

    .line 10
    .line 11
    if-ge v0, v1, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, Llfb;->a:Llfc;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Llfc;->b(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Llfb;->a:Llfc;

    .line 22
    .line 23
    iget p0, p0, Llfb;->b:I

    .line 24
    .line 25
    invoke-virtual {v1}, Llfc;->a()Llgy;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Llgy;->p()Llhz;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Llgh;->w()Llgq;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, p0}, Llgq;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance v1, Llgi;

    .line 42
    .line 43
    invoke-direct {v1, p0, v0}, Llgi;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    iget v0, p0, Llfb;->b:I

    .line 48
    .line 49
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    iput v0, p0, Llfb;->b:I

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual {p0}, Llct;->b()V

    .line 55
    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    :goto_1
    return-object v1
    .line 59
.end method
