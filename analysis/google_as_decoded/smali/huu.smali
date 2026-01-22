.class public final Lhuu;
.super Ljava/lang/Exception;
.source "PG"


# instance fields
.field public final a:Lhut;

.field public final b:I


# direct methods
.method public constructor <init>(Lkob;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lkob;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p1, Lkob;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/lang/Throwable;

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0, v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, Lkob;->d:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lhut;

    .line 15
    .line 16
    iput-object v0, p0, Lhuu;->a:Lhut;

    .line 17
    .line 18
    iget p1, p1, Lkob;->a:I

    .line 19
    .line 20
    iput p1, p0, Lhuu;->b:I

    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
.end method

.method public static a()Lkob;
    .locals 2

    .line 1
    new-instance v0, Lkob;

    .line 2
    .line 3
    invoke-direct {v0}, Lkob;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    iput v1, v0, Lkob;->a:I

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
.end method
