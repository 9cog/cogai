.class public final La3/o;
.super La3/l;
.source "SourceFile"


# instance fields
.field private final c:Lz2/e;


# direct methods
.method public constructor <init>(Lz2/e;)V
    .locals 1

    const-string v0, "Method is not supported by connectionless client. APIs supporting connectionless client must not call this method."

    invoke-direct {p0, v0}, La3/l;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, La3/o;->c:Lz2/e;

    return-void
.end method
