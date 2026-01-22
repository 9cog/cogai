.class final Llss;
.super Llsr;
.source "PG"


# instance fields
.field final a:Llst;

.field final synthetic b:Llsq;


# direct methods
.method public constructor <init>(Llsq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llss;->b:Llsq;

    .line 2
    .line 3
    invoke-direct {p0}, Llsr;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Llst;

    .line 7
    .line 8
    invoke-direct {p1}, Llst;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Llss;->a:Llst;

    .line 12
    .line 13
    return-void
    .line 14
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


# virtual methods
.method public final b(B)V
    .locals 0

    .line 1
    iget-object p0, p0, Llss;->a:Llst;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Llst;->write(I)V

    .line 4
    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final f([BI)V
    .locals 1

    .line 1
    iget-object p0, p0, Llss;->a:Llst;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p1, v0, p2}, Llst;->write([BII)V

    .line 5
    .line 6
    .line 7
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final n()Llsz;
    .locals 2

    .line 1
    iget-object v0, p0, Llss;->a:Llst;

    .line 2
    .line 3
    iget-object p0, p0, Llss;->b:Llsq;

    .line 4
    .line 5
    invoke-virtual {v0}, Llst;->b()[B

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Llst;->a()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0, v1, v0}, Llsq;->b([BI)Llsz;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
    .line 18
.end method
