.class public final Lmjx;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Z

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method private constructor <init>(Lkzx;)V
    .locals 2

    const/4 v0, 0x0

    .line 4
    sget-object v1, Lkyq;->a:Lkyt;

    invoke-direct {p0, p1, v0, v1}, Lmjx;-><init>(Lkzx;ZLkyt;)V

    return-void
.end method

.method private constructor <init>(Lkzx;ZLkyt;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmjx;->c:Ljava/lang/Object;

    iput-boolean p2, p0, Lmjx;->a:Z

    iput-object p3, p0, Lmjx;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lmjz;Lkzi;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmjx;->c:Ljava/lang/Object;

    iput-object p2, p0, Lmjx;->b:Ljava/lang/Object;

    iput-boolean p3, p0, Lmjx;->a:Z

    return-void
.end method

.method public constructor <init>(Lmkx;Lkzi;Z)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmjx;->b:Ljava/lang/Object;

    iput-object p2, p0, Lmjx;->c:Ljava/lang/Object;

    iput-boolean p3, p0, Lmjx;->a:Z

    return-void
.end method

.method public static e(C)Lmjx;
    .locals 3

    .line 1
    new-instance v0, Lkyn;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lkyn;-><init>(C)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lmjx;

    .line 7
    .line 8
    new-instance v1, Lkzu;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-direct {v1, v0, v2}, Lkzu;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v1}, Lmjx;-><init>(Lkzx;)V

    .line 15
    .line 16
    .line 17
    return-object p0
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public static f(Ljava/lang/String;)Lmjx;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move v0, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v2

    .line 12
    :goto_0
    const-string v3, "The separator may not be the empty string."

    .line 13
    .line 14
    invoke-static {v0, v3}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    invoke-static {p0}, Lmjx;->e(C)Lmjx;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    new-instance v0, Lmjx;

    .line 33
    .line 34
    new-instance v1, Lkzu;

    .line 35
    .line 36
    invoke-direct {v1, p0, v2}, Lkzu;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-direct {v0, v1}, Lmjx;-><init>(Lkzx;)V

    .line 40
    .line 41
    .line 42
    return-object v0
    .line 43
    .line 44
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public static g(Ljava/lang/String;)Lmjx;
    .locals 3

    .line 1
    new-instance v0, Lkzc;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lkzc;-><init>(Ljava/util/regex/Pattern;)V

    .line 8
    .line 9
    .line 10
    const-string p0, ""

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lkyu;->a(Ljava/lang/CharSequence;)Lbdy;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    iget-object p0, p0, Lbdy;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Ljava/util/regex/Matcher;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    xor-int/lit8 p0, p0, 0x1

    .line 25
    .line 26
    const-string v1, "The pattern may not match the empty string: %s"

    .line 27
    .line 28
    invoke-static {p0, v1, v0}, Lhgz;->af(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    new-instance p0, Lmjx;

    .line 32
    .line 33
    new-instance v1, Lkzu;

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    invoke-direct {v1, v0, v2}, Lkzu;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0, v1}, Lmjx;-><init>(Lkzx;)V

    .line 40
    .line 41
    .line 42
    return-object p0
    .line 43
    .line 44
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method


# virtual methods
.method public final a(Ljava/lang/CharSequence;)Ljava/lang/Iterable;
    .locals 1

    .line 1
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lkzw;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, Lkzw;-><init>(Lmjx;Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-object v0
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

.method public final b(Ljava/lang/CharSequence;)Ljava/util/Iterator;
    .locals 1

    .line 1
    iget-object v0, p0, Lmjx;->c:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {v0, p0, p1}, Lkzx;->a(Lmjx;Ljava/lang/CharSequence;)Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final c(Ljava/lang/CharSequence;)Ljava/util/List;
    .locals 1

    .line 1
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lmjx;->b(Ljava/lang/CharSequence;)Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {p1}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final d()Lmjx;
    .locals 3

    .line 1
    iget-object v0, p0, Lmjx;->b:Ljava/lang/Object;

    .line 2
    .line 3
    new-instance v1, Lmjx;

    .line 4
    .line 5
    check-cast v0, Lkyt;

    .line 6
    .line 7
    iget-object p0, p0, Lmjx;->c:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, p0, v2, v0}, Lmjx;-><init>(Lkzx;ZLkyt;)V

    .line 11
    .line 12
    .line 13
    return-object v1
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final h()Lmjx;
    .locals 3

    .line 1
    sget-object v0, Lkys;->b:Lkyt;

    .line 2
    .line 3
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lmjx;

    .line 7
    .line 8
    iget-object v2, p0, Lmjx;->c:Ljava/lang/Object;

    .line 9
    .line 10
    iget-boolean p0, p0, Lmjx;->a:Z

    .line 11
    .line 12
    invoke-direct {v1, v2, p0, v0}, Lmjx;-><init>(Lkzx;ZLkyt;)V

    .line 13
    .line 14
    .line 15
    return-object v1
    .line 16
    .line 17
    .line 18
.end method
