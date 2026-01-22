.class Lb0/h$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb0/h;->d(Ljava/util/concurrent/Executor;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:I

.field final synthetic f:Lb5/a;

.field final synthetic g:Lb0/h;


# direct methods
.method constructor <init>(Lb0/h;ILb5/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lb0/h$c;->g:Lb0/h;

    iput p2, p0, Lb0/h$c;->e:I

    iput-object p3, p0, Lb0/h$c;->f:Lb5/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lb0/h$c;->g:Lb0/h;

    iget v1, p0, Lb0/h$c;->e:I

    iget-object v2, p0, Lb0/h$c;->f:Lb5/a;

    invoke-virtual {v0, v1, v2}, Lb0/h;->e(ILjava/util/concurrent/Future;)V

    return-void
.end method
