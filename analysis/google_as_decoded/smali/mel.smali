.class public final Lmel;
.super Ljava/io/IOException;
.source "PG"


# instance fields
.field public final a:Llwf;


# direct methods
.method public constructor <init>(Lnqj;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lnqj;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p1, Lnqj;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/lang/Throwable;

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0, v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p1, Lnqj;->c:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Llwf;

    .line 18
    .line 19
    iput-object p1, p0, Lmel;->a:Llwf;

    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method
