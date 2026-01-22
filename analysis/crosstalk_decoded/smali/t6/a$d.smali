.class Lt6/a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf7/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation


# instance fields
.field private final e:Lt6/c;


# direct methods
.method private constructor <init>(Lt6/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lt6/a$d;->e:Lt6/c;

    return-void
.end method

.method synthetic constructor <init>(Lt6/c;Lt6/a$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lt6/a$d;-><init>(Lt6/c;)V

    return-void
.end method


# virtual methods
.method public a(Lf7/c$d;)Lf7/c$c;
    .locals 1

    iget-object v0, p0, Lt6/a$d;->e:Lt6/c;

    invoke-virtual {v0, p1}, Lt6/c;->a(Lf7/c$d;)Lf7/c$c;

    move-result-object p1

    return-object p1
.end method

.method public synthetic b()Lf7/c$c;
    .locals 1

    invoke-static {p0}, Lf7/b;->a(Lf7/c;)Lf7/c$c;

    move-result-object v0

    return-object v0
.end method

.method public d(Ljava/lang/String;Ljava/nio/ByteBuffer;Lf7/c$b;)V
    .locals 1

    iget-object v0, p0, Lt6/a$d;->e:Lt6/c;

    invoke-virtual {v0, p1, p2, p3}, Lt6/c;->d(Ljava/lang/String;Ljava/nio/ByteBuffer;Lf7/c$b;)V

    return-void
.end method

.method public e(Ljava/lang/String;Ljava/nio/ByteBuffer;)V
    .locals 2

    iget-object v0, p0, Lt6/a$d;->e:Lt6/c;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, p2, v1}, Lt6/c;->d(Ljava/lang/String;Ljava/nio/ByteBuffer;Lf7/c$b;)V

    return-void
.end method

.method public h(Ljava/lang/String;Lf7/c$a;Lf7/c$c;)V
    .locals 1

    iget-object v0, p0, Lt6/a$d;->e:Lt6/c;

    invoke-virtual {v0, p1, p2, p3}, Lt6/c;->h(Ljava/lang/String;Lf7/c$a;Lf7/c$c;)V

    return-void
.end method

.method public i(Ljava/lang/String;Lf7/c$a;)V
    .locals 1

    iget-object v0, p0, Lt6/a$d;->e:Lt6/c;

    invoke-virtual {v0, p1, p2}, Lt6/c;->i(Ljava/lang/String;Lf7/c$a;)V

    return-void
.end method
