.class final La3/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic e:La3/c0;


# direct methods
.method constructor <init>(La3/c0;)V
    .locals 0

    iput-object p1, p0, La3/z;->e:La3/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, La3/z;->e:La3/c0;

    invoke-static {v0}, La3/c0;->H1(La3/c0;)La3/b0;

    move-result-object v0

    new-instance v1, Ly2/a;

    const/4 v2, 0x4

    invoke-direct {v1, v2}, Ly2/a;-><init>(I)V

    invoke-interface {v0, v1}, La3/b0;->d(Ly2/a;)V

    return-void
.end method
