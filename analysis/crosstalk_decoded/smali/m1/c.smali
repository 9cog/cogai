.class public final synthetic Lm1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lm1/h;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lm1/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm1/c;->e:Ljava/lang/String;

    iput-object p2, p0, Lm1/c;->f:Lm1/h;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lm1/c;->e:Ljava/lang/String;

    iget-object v1, p0, Lm1/c;->f:Lm1/h;

    invoke-static {v0, v1}, Lm1/d;->a(Ljava/lang/String;Lm1/h;)V

    return-void
.end method
