.class public final synthetic Lh0/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lh0/o0;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lh0/o0;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/f0;->e:Lh0/o0;

    iput p2, p0, Lh0/f0;->f:I

    iput p3, p0, Lh0/f0;->g:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lh0/f0;->e:Lh0/o0;

    iget v1, p0, Lh0/f0;->f:I

    iget v2, p0, Lh0/f0;->g:I

    invoke-static {v0, v1, v2}, Lh0/o0;->a(Lh0/o0;II)V

    return-void
.end method
