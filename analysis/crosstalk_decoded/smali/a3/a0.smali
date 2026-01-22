.class final La3/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic e:Lv3/l;

.field final synthetic f:La3/c0;


# direct methods
.method constructor <init>(La3/c0;Lv3/l;)V
    .locals 0

    iput-object p1, p0, La3/a0;->f:La3/c0;

    iput-object p2, p0, La3/a0;->e:Lv3/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, La3/a0;->f:La3/c0;

    iget-object v1, p0, La3/a0;->e:Lv3/l;

    invoke-static {v0, v1}, La3/c0;->I1(La3/c0;Lv3/l;)V

    return-void
.end method
