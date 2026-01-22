.class public final Ljyp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljxh;


# direct methods
.method public constructor <init>()V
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


# virtual methods
.method public final bridge synthetic a(Lmby;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p0, Ljyq;

    .line 2
    .line 3
    invoke-direct {p0}, Ljyq;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljyq;->b()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Ljyq;->c(Lmby;)Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Llre;->i(Ljava/io/File;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Ljava/io/RandomAccessFile;

    .line 17
    .line 18
    const-string v0, "rw"

    .line 19
    .line 20
    invoke-direct {p1, p0, v0}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object p1
    .line 24
    .line 25
.end method
